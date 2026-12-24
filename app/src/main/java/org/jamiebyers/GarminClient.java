package org.jamiebyers;

import org.jamiebyers.GarminInfoClasses.*;

// Http Client imports
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

// Util imports
import java.util.List;

import java.net.URI;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDate;

public class GarminClient implements ClientMethods {
    private ObjectMapper mapper = new ObjectMapper();

    private HttpClient httpClient;
    private Database db;

    private String APIKey;
    private String authToken;
    public final String today = ClientMethods.super.getTodaysData();
    public final String lastMonth = LocalDate.now().minusMonths(1).toString();
    GarminInfo garminInfo;

    public GarminClient(HttpClient httpClient, Database db) {
        this.db = db;
        this.httpClient = httpClient;

        this.APIKey = this.db.getUser("JamieByers").garmin_api_key();

        try {
            this.authToken = getAuthToken();
        } catch (Exception e) {
            throw new RuntimeException("Failed to get auth token", e);
        }
    }

    private String getAuthToken() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(
                        "https://personal.connectapi.garmin.com/personalapitoken-service/personal-api/personal-api-key/token"))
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
        System.out.println(response);
        return response.body().toString();
    }

    // Information to collect from Garmin
    // - Sleep data : /sleep-service/sleep/dailySleep?date=today
    // - Sleep summary data :
    // /sleep-service/sleep/dailySleepSummariesByDate?startDate=today&endDate=otherDay
    // - User Summary : /usersummary-service/usersummary/daily?calendarDate=today
    // - User Summaries :
    // /usersummary-service/v2/dailysummaries?startDate=today&endDate=otherDay
    // - Heart Rate Data : /wellness-service/wellness/dailyHeartRate?date=today
    // - Heart Rate Zones :
    // /biometric-service/heartRateZones/v2?generateDefaults=true
    // - HRV Data : /hrv-service/hrv/{calendarDate}

    public GarminInfo getGarmin() throws Exception {
        this.garminInfo = new GarminInfo();

        getSummary();
        getTodaySleep();
        getSleepSummaries();
        getHeartRate();
        getHeartRateZones();
        getHRV();
        getDailySummaries();

        return garminInfo;
    }

    public Object getSummary() {
        garminInfo.summary = (GarminDailySummary) getData(
                "/usersummary-service/usersummary/daily?calendarDate=" + today, GarminDailySummary.class);
        return garminInfo.summary;
    }

    public Object getTodaySleep() {
        garminInfo.todaySleep = (GarminSleep) getData("/sleep-service/sleep/dailySleep?date=" + today,
                GarminSleep.class);
        return garminInfo.todaySleep;
    }

    public Object getSleepSummaries() throws Exception {
        garminInfo.sleepSummaries = (List<GarminSleep>) getDataArray(
                "/sleep-service/sleep/dailySleepSummariesByDate?startDate=" + lastMonth + "&endDate=" + today,
                GarminSleep.class);
        return garminInfo.sleepSummaries;
    }

    public Object getHeartRate() {
        garminInfo.heartRate = (GarminHeartRate) getData("/wellness-service/wellness/dailyHeartRate?date=" + today,
                GarminHeartRate.class);
        return garminInfo.heartRate;
    }

    public Object getHeartRateZones() throws Exception {
        garminInfo.heartRateZones = (GarminHeartRateZones) getDataArray(
                "/biometric-service/heartRateZones/v2?generateDefaults=true", GarminHeartRateZones.class).get(0);
        return garminInfo.heartRateZones;
    }

    public Object getHRV() {
        garminInfo.hrv = (GarminHRV) getData("/hrv-service/hrv/" + today, GarminHRV.class);
        return garminInfo.hrv;
    }

    public Object getDailySummaries() throws Exception {
        String dailySummariesResponse = sendRequest(
                "/usersummary-service/v2/dailysummaries?startDate=" + lastMonth + "&endDate=" + today);
        JsonNode dailySummariesDataFieldValue = mapper.readTree(dailySummariesResponse).get("data");
        garminInfo.dailySummaries = mapper.readValue(dailySummariesDataFieldValue.toString(),
                mapper.getTypeFactory().constructCollectionType(List.class, GarminDailySummary.class));
        return garminInfo.dailySummaries;
    }

    public <T> T getData(String endpoint, Class<T> outClass) {
        try {
            String response = sendRequest(endpoint);
            return mapper.readValue(response, outClass);
        } catch (Exception e) {
            System.out.println("Failed to get " + endpoint);
            System.out.println(e.getStackTrace());
            return null;
        }
    }

    public <T> List<T> getDataArray(String endpoint, Class<T> outClass) throws Exception {
        String response = sendRequest(endpoint);
        return mapper.readValue(response, mapper.getTypeFactory().constructCollectionType(List.class, outClass));
    }

    public void debug(String endpoint) {
        try {
            String response = sendRequest(endpoint);
            System.out.println("Response for " + endpoint + ": " + response);

        } catch (Exception e) {
            System.err.println("Error collecting data: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
