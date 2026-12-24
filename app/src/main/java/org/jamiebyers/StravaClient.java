package org.jamiebyers;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.time.Instant;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.cdimascio.dotenv.Dotenv;

public class StravaClient {
    HttpClient httpClient;
    Database db;

    ObjectMapper mapper = new ObjectMapper();

    String STRAVA_ACCESS_TOKEN;
    String STRAVA_CLIENT_ID;
    String STRAVA_CLIENT_SECRET;
    String STRAVA_REFRESH_TOKEN;
    String STRAVA_EXPIRES_AT;


    public StravaClient(HttpClient httpClient, Database db) {
        this.httpClient = httpClient;
        this.db = db;

        UserInfo userInfo = db.getUser("JamieByers");

        this.STRAVA_ACCESS_TOKEN = userInfo.strava_access_token();
        this.STRAVA_CLIENT_ID = userInfo.strava_client_id();
        this.STRAVA_CLIENT_SECRET = userInfo.strava_client_secret();
        this.STRAVA_REFRESH_TOKEN = userInfo.strava_refresh_token();
        this.STRAVA_EXPIRES_AT = userInfo.strava_expires_at();

        sendRequest("athlete/zones");
    }

    private void sendRequest(String endpoint) {
        String expiresAt = db.getUser("JamieByers").strava_expires_at();
        if (Integer.parseInt(expiresAt) <= Instant.now().getEpochSecond() + 3600) {
            refreshAuthToken();
        }


        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://www.strava.com/api/v3/" + endpoint))
            .GET()
            .header("Authorization", "Bearer " + STRAVA_ACCESS_TOKEN)
            .build();

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println(response);
            System.out.println(response.body());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void refreshAuthToken() {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://www.strava.com/oauth/token"))
            .header("Content-Type", "application/x-www-form-urlencoded")
            .POST(BodyPublishers.ofString(
                "client_id=" + STRAVA_CLIENT_ID +
                "&client_secret=" + STRAVA_CLIENT_SECRET +
                "&grant_type=refresh_token" +
                "&refresh_token=" + STRAVA_REFRESH_TOKEN
            ))
            .build();

        try {
            HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
            );

            System.out.println(response.body());

            JsonNode response_json = mapper.readTree(response.body());
            String NEW_REFRESH_TOKEN = response_json.get("refresh_token").asText();
            String NEW_EXPIRES_AT = response_json.get("expires_at").asText();
            String NEW_ACCESS_TOKEN = response_json.get("access_token").asText();

            Map<String, String> updates = Map.of(
                "strava_refresh_token", NEW_REFRESH_TOKEN,
                "strava_expires_at", NEW_EXPIRES_AT,
                "strava_access_token", NEW_ACCESS_TOKEN
            );

            this.STRAVA_REFRESH_TOKEN = NEW_REFRESH_TOKEN;
            this.STRAVA_EXPIRES_AT = NEW_EXPIRES_AT;
            this.STRAVA_ACCESS_TOKEN = NEW_ACCESS_TOKEN;

            db.updateUser("JamieByers", updates);


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
