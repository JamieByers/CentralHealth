package org.jamiebyers;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpHeaders;
import com.fasterxml.jackson.databind.JsonNode;
import java.net.URI;

import io.github.cdimascio.dotenv.Dotenv;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.jamiebyers.GymGroupInfoClasses.CheckInHistory;

public class GymGroupClient implements ClientMethods {
    HttpClient httpClient;

    private String USERNAME;
    private String PIN;

    private String uuid;
    private String cookie;

    private final String BASE_URL = "https://thegymgroup.netpulse.com";

    ObjectMapper mapper = new ObjectMapper();
    String today = ClientMethods.super.getTodaysDataISO();
    String oneYearAgo = ClientMethods.super.getOneYearAgoISO();

    public GymGroupClient(HttpClient httpClient) {
        this.httpClient = httpClient;

        try {
            logInToAPI();
            getCheckInHistory();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public String sendRequest(String endpoint) throws Exception {
        String url = BASE_URL + endpoint;

        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI(url))
            .header("Accept", "application/json")
            .header("Content-Type", "application/x-www-form-urlencoded")
            .header("User-Agent", "okhttp/3.12.3")
            .header("cookie", cookie)
            .header("x-np-user-agent",
                "clientType=MOBILE_DEVICE; devicePlatform=ANDROID; deviceUid=; " +
                "applicationName=The Gym Group; applicationVersion=5.0; applicationVersionCode=38")
            .build();

        HttpResponse<?> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println(response);
        System.out.println(response.body());

        return response.body().toString();


    }

    private void getUsernameAndPin() {
        Dotenv dotenv = Dotenv.load();
        this.USERNAME = dotenv.get("USERNAME");
        this.PIN = dotenv.get("PIN");

        System.out.println(USERNAME);
        System.out.println(PIN);
    }

    private void logInToAPI() throws Exception {
        getUsernameAndPin();

        String formData = String.format(
            "username=%s&password=%s",
            URLEncoder.encode(USERNAME, StandardCharsets.UTF_8),
            URLEncoder.encode(PIN, StandardCharsets.UTF_8)
        );

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://thegymgroup.netpulse.com/np/exerciser/login"))
            .header("Accept", "application/json")
            .header("Content-Type", "application/x-www-form-urlencoded")
            .header("User-Agent", "okhttp/3.12.3")
            .header("x-np-user-agent",
                "clientType=MOBILE_DEVICE; devicePlatform=ANDROID; deviceUid=; " +
                "applicationName=The Gym Group; applicationVersion=5.0; applicationVersionCode=38")
            .POST(HttpRequest.BodyPublishers.ofString(formData))
            .build();

        HttpResponse<String> response = httpClient.send(
            request,
            HttpResponse.BodyHandlers.ofString()
        );

        HttpHeaders headers = response.headers();
        this.cookie = headers
            .firstValue("Set-Cookie")
            .orElseThrow(() -> new RuntimeException("No cookie received"));

        JsonNode json = mapper.readTree(response.body());
        this.uuid = json.get("uuid").asText();


        System.out.println(uuid);
    }

    public CheckInHistory getCheckInHistory() throws Exception {
        String startDate = oneYearAgo;
        String endDate = today;
        String endpoint = "/np/exercisers/" + uuid + "/check-ins/history" + "?startDate=" + startDate + "&endDate=" + endDate;

        String src = sendRequest(endpoint);

        CheckInHistory checkInHistory = mapper.readValue(src, CheckInHistory.class);
        return checkInHistory;
    }
}
