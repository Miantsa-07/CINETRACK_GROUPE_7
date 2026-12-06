package cinetrack.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String DEFAULT_URL = "jdbc:postgresql://localhost:5432/CineTrack";
    private static final String DEFAULT_USER = "postgres";
    private static final String DEFAULT_PASSWORD = "";

    private static String resolveConfig(String key, String defaultValue) {
        String sysProp = System.getProperty(key);
        if (sysProp != null && !sysProp.isBlank()) {
            return sysProp;
        }
        String envVar = System.getenv(key);
        if (envVar != null && !envVar.isBlank()) {
            return envVar;
        }
        return defaultValue;
    }

    public static Connection getConnection() throws SQLException {
        String url = resolveConfig("DB_URL", DEFAULT_URL);
        String user = resolveConfig("DB_USER", DEFAULT_USER);
        String password = resolveConfig("DB_PASSWORD", DEFAULT_PASSWORD);

        return DriverManager.getConnection(url, user, password);
    }
}