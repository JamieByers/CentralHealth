
package org.jamiebyers;

import java.sql.*;
import io.github.cdimascio.dotenv.Dotenv;
import java.util.Map;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;


record UserInfo(
    String name,
    String garmin_api_key,
    String gym_username,
    String gym_pin,
    String strava_access_token,
    String strava_refresh_token,
    String strava_expires_at,
    String strava_client_id,
    String strava_client_secret
) {}

public class Database {

    private final String URL = "jdbc:postgresql://localhost:5432/CentralHealth";
    private final String USER = "jamiebyers";

    private final Dotenv dotenv = Dotenv.load();
    private final String ENCRYPTION_KEY = dotenv.get("ENCRYPTION_KEY");

    Connection db;

    public Database() {
        this.connect();
    }

    public UserInfo getUser(String name) {

        String sql = """
            SELECT
                name,
                pgp_sym_decrypt(garmin_api_key, ?) AS garmin_api_key,
                pgp_sym_decrypt(gym_username, ?) AS gym_username,
                pgp_sym_decrypt(gym_pin, ?) AS gym_pin,
                pgp_sym_decrypt(strava_access_token, ?) AS strava_access_token,
                pgp_sym_decrypt(strava_refresh_token, ?) AS strava_refresh_token,
                strava_expires_at,
                pgp_sym_decrypt(strava_client_id, ?) AS strava_client_id,
                pgp_sym_decrypt(strava_client_secret, ?) AS strava_client_secret
            FROM users
            WHERE name = ?
            """;

        try (PreparedStatement st = db.prepareStatement(sql)) {

            for (int i = 1; i <= 7; i++) {
                st.setString(i, ENCRYPTION_KEY);
            }

            st.setString(8, name);

            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return new UserInfo(
                        rs.getString("name"),
                        rs.getString("garmin_api_key"),
                        rs.getString("gym_username"),
                        rs.getString("gym_pin"),
                        rs.getString("strava_access_token"),
                        rs.getString("strava_refresh_token"),
                        rs.getString("strava_expires_at"),
                        rs.getString("strava_client_id"),
                        rs.getString("strava_client_secret")
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("No user found with name: " + name);
        return null;
    }

    public void createUser(
        String name,
        String garmin_api_key,
        String gym_username,
        String gym_pin,
        String strava_access_token,
        String strava_refresh_token,
        String strava_expires_at,
        String strava_client_id,
        String strava_client_secret
    ) {

        String sql = """
            INSERT INTO users (
                name,
                strava_access_token,
                strava_refresh_token,
                strava_expires_at,
                strava_client_id,
                strava_client_secret,
                gym_username,
                gym_pin,
                garmin_api_key
            )
            VALUES (
                ?,
                pgp_sym_encrypt(?, ?),
                pgp_sym_encrypt(?, ?),
                ?,
                pgp_sym_encrypt(?, ?),
                pgp_sym_encrypt(?, ?),
                pgp_sym_encrypt(?, ?),
                pgp_sym_encrypt(?, ?),
                pgp_sym_encrypt(?, ?)
            )
            """;

        if (!userExists(name)) {
            try (PreparedStatement st = db.prepareStatement(sql)) {

                st.setString(1, name);

                st.setString(2, strava_access_token);
                st.setString(3, ENCRYPTION_KEY);

                st.setString(4, strava_refresh_token);
                st.setString(5, ENCRYPTION_KEY);

                st.setString(6, strava_expires_at);

                st.setString(7, strava_client_id);
                st.setString(8, ENCRYPTION_KEY);

                st.setString(9, strava_client_secret);
                st.setString(10, ENCRYPTION_KEY);

                st.setString(11, gym_username);
                st.setString(12, ENCRYPTION_KEY);

                st.setString(13, gym_pin);
                st.setString(14, ENCRYPTION_KEY);

                st.setString(15, garmin_api_key);
                st.setString(16, ENCRYPTION_KEY);

                st.executeUpdate();
                System.out.println("User created successfully: " + name);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }


    public boolean updateUser(String name, Map<String, String> updates) {

        Set<String> encryptedFields = Set.of(
            "strava_access_token",
            "strava_refresh_token",
            "strava_client_id",
            "strava_client_secret",
            "gym_username",
            "gym_pin",
            "garmin_api_key"
        );

        Set<String> allowedFields = new HashSet<>(encryptedFields);
        allowedFields.add("name");
        allowedFields.add("strava_expires_at");

        if (updates.isEmpty()) return false;

        List<String> assignments = new ArrayList<>();

        for (String field : updates.keySet()) {
            if (!allowedFields.contains(field)) {
                throw new IllegalArgumentException("Invalid field: " + field);
            }

            if (encryptedFields.contains(field)) {
                assignments.add(field + " = pgp_sym_encrypt(?, ?)");
            } else {
                assignments.add(field + " = ?");
            }
        }

        String sql = "UPDATE users SET "
            + String.join(", ", assignments)
            + " WHERE name = ?";

        try (PreparedStatement st = db.prepareStatement(sql)) {

            int index = 1;

            for (Map.Entry<String, String> entry : updates.entrySet()) {

                st.setString(index++, entry.getValue());

                if (encryptedFields.contains(entry.getKey())) {
                    st.setString(index++, ENCRYPTION_KEY);
                }
            }

            st.setString(index, name);

            int rowsUpdated = st.executeUpdate();

            if (rowsUpdated == 0) {
                System.out.println("No user found with name: " + name);
                return false;
            }

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    private boolean userExists(String name) {
        String sql = "SELECT 1 FROM users WHERE name = ?";

        try (PreparedStatement ps = db.prepareStatement(sql)) {
            ps.setString(1, name);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    private void connect() {
        try {
            this.db = DriverManager.getConnection(URL, USER, "");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

