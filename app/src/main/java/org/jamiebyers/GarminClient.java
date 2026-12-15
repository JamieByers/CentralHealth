package org.jamiebyers;

import org.jamiebyers.InfoClasses.*;

// Http Client imports
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

// Util imports
import java.util.List;
import java.util.Map;

import java.net.URI;
import io.github.cdimascio.dotenv.Dotenv;
import com.fasterxml.jackson.databind.ObjectMapper;



public class GarminClient implements ClientMethods {
    private HttpClient httpClient;
    private String APIKey;
    private String authToken;
    public final String today = ClientMethods.super.getTodaysData();

    public GarminClient(HttpClient httpClient) {
        Dotenv dotenv = Dotenv.load();

        this.APIKey = dotenv.get("GARMIN_API_KEY");
        this.httpClient = httpClient;

        try {
            this.authToken = getAuthToken();
        } catch (Exception e) {
            throw new RuntimeException("Failed to get auth token", e);
        }
    }

    private String getAuthToken() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://personal.connectapi.garmin.com/personalapitoken-service/personal-api/personal-api-key/token"))
                .header("Authorization", "ApiKey " + APIKey)
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();


        HttpResponse<?> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body().toString();
    }

    public String sendRequest(String endpoint) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://personal.connectapi.garmin.com" + endpoint))
                .header("Authorization", "Bearer " + authToken)
                .GET()
                .build();

        HttpResponse<?> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body().toString();
    }


    // Information to collect from Garmin
    // - Sleep data         : /sleep-service/sleep/dailySleep?date=today
    // - Sleep summary data : /sleep-service/sleep/dailySleepSummariesByDate?startDate=today&endDate=otherDay
    // - User Summary       : /usersummary-service/usersummary/daily?calendarDate=today
    // - User Summaries     : /usersummary-service/v2/dailysummaries?startDate=today&endDate=otherDay
    // - Heart Rate Data    : /wellness-service/wellness/dailyHeartRate?date=today
    // - Heart Rate Zones   : /biometric-service/heartRateZones/v2?generateDefaults=true
    // - HRV Data           : /hrv-service/hrv/{calendarDate}

    // TODO : Implement following endpoints
            // "/sleep-service/sleep/dailySleepSummariesByDate?startDate=today&endDate=otherDay",
            // "/usersummary-service/usersummary/daily?calendarDate=today",
            // "/usersummary-service/v2/dailysummaries?startDate=today&endDate=otherDay",
            // "/hrv-service/hrv/{calendarDate}"

    public void collectAllData() throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        List<String> endpoints = List.of(
            "/sleep-service/sleep/dailySleep?date="+today,
            "/wellness-service/wellness/dailyHeartRate?date="+today,
            "/biometric-service/heartRateZones/v2?generateDefaults=true", // FIX : returns json as [{}] so need to get {}
            "/usersummary-service/usersummary/daily?calendarDate="+today
        );

        GarminInfo garminInfo = new GarminInfo();

        for (String endpoint : endpoints) {
            String response = sendRequest(endpoint);

            mapper.readerForUpdating(garminInfo).readValue(response);
        }

        garminInfo.display();
    }



    public void debug() {
        try {
            System.out.println(sendRequest("/biometric-service/heartRateZones/v2?generateDefaults=true"));
        } catch (Exception e) {
            System.err.println("Error collecting data: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
