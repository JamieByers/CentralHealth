package org.jamiebyers;

import com.sun.net.httpserver.HttpServer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpExchange;
import java.net.http.HttpClient;
import java.net.InetSocketAddress;
import org.jamiebyers.GarminInfoClasses.*;
import java.util.Map;

public class API {
    HttpServer server;
    HttpClient httpClient = HttpClient.newBuilder().build();
    Database db = new Database();

    ObjectMapper mapper = new ObjectMapper();

    GarminClient garminClient;
    GarminInfo garminInfo;

    GymGroupClient gymGroupClient;

    Settings settings;

    public API() throws Exception {
        this.server = HttpServer.create(new InetSocketAddress(8080), 0);

        this.garminClient = new GarminClient(httpClient, db);
        this.gymGroupClient = new GymGroupClient(httpClient, db);

        this.handleSettings();

        this.initialise();
        this.server.start();

    }


    private void initialise() {
        // setupGarminConext();
        // setupGymGroupContext();

        StravaClient sc = new StravaClient(httpClient, db);

        createOkResponseContext("/api/settings", settings);
    }

    private void setupGymGroupContext() {
        try {
            createOkResponseContext("/api/checkIns", gymGroupClient.getCheckInHistory());

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void setupGarminConext() {
        try {
            createOkResponseContext("/api/garmin", garminClient.getGarmin());
        } catch (Exception e) {
            System.out.println("Could not get garmin info");
            e.printStackTrace();
        }

        createOkResponseContext("/api/garmin/todaySleep", garminClient.getTodaySleep());
        createOkResponseContext("/api/garmin/heartRate", garminClient.getHeartRate());
        createOkResponseContext("/api/garmin/hrv", garminClient.getHRV());

        try {
            createOkResponseContext("/api/garmin/heartRateZones", garminClient.getHeartRateZones());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void createOkResponseContext(String endpoint, Object data) {
        this.server.createContext(endpoint, (HttpExchange exchange) -> {
            sendResponseOk(data, exchange);
        });

    }

    private void sendResponseOk(Object data, HttpExchange exchange) {
        try {
            byte[] json = mapper.writeValueAsString(data).getBytes();
            exchange.sendResponseHeaders(200, json.length);
            exchange.getResponseBody().write(json);

        } catch (Exception e) {
            System.out.println("Could not send response to httpClient");
            e.printStackTrace();
        } finally {
            exchange.close();
        }

    }

    private void handleSettings() {
        this.settings = new Settings();
        this.settings.setWeeklyGymGoal(4);
    }

}
