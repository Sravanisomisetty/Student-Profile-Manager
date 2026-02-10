package com.example.sms.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DBConnection {

    private static final Logger logger = LoggerFactory.getLogger(DBConnection.class);
    private static Connection connection = null;
    private static final Object lock = new Object();
    private static final Properties properties = new Properties();
    private static boolean initialized = false;

    static {
        try (InputStream input = DBConnection.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (input == null) {
                logger.error("Sorry, unable to find application.properties");
            } else {
                properties.load(input);
                // Load the database driver
                Class.forName(properties.getProperty("db.driver"));
            }
        } catch (Exception e) {
            logger.error("Error loading database properties: ", e);
        }
    }

    private static Connection createConnection() throws SQLException {
        String url = properties.getProperty("db.url");
        String username = properties.getProperty("db.username");
        String password = properties.getProperty("db.password");

        return DriverManager.getConnection(url, username, password);
    }

    public static Connection getConnection() {
        synchronized (lock) {
            try {
                if (connection == null || connection.isClosed()) {
                    connection = createConnection();
                    logger.info("Database connection created successfully.");
                    if (!initialized) {
                        try {
                            initializeDatabase(connection);
                        } catch (Exception e) {
                            logger.error("Error initializing database: ", e);
                        }
                    }
                }
            } catch (SQLException e) {
                logger.error("Database connection error: ", e);
            }
            return connection;
        }
    }

    private static void initializeDatabase(Connection conn) throws IOException, SQLException {
        synchronized (lock) {
            if (initialized) return;
            runScriptIfPresent(conn, "db/schema.sql");
            runScriptIfPresent(conn, "db/data.sql");
            initialized = true;
            logger.info("Database initialization completed.");
        }
    }

    private static void runScriptIfPresent(Connection conn, String resourcePath) throws IOException, SQLException {
        try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (in == null) {
                logger.warn("Resource not found on classpath: {}", resourcePath);
                return;
            }
            StringBuilder sb = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line).append('\n');
                }
            }
            String[] statements = sb.toString().split(";");
            boolean previousAutoCommit = conn.getAutoCommit();
            conn.setAutoCommit(true);
            try (Statement stmt = conn.createStatement()) {
                for (String s : statements) {
                    String sql = s.trim();
                    if (sql.isEmpty()) continue;
                    try {
                        stmt.execute(sql);
                    } catch (SQLException ex) {
                        logger.warn("Failed to execute statement (continuing): {}", sql, ex);
                    }
                }
            }
            conn.setAutoCommit(previousAutoCommit);
        }
    }

    public static void closeConnection() {
        synchronized (lock) {
            try {
                if (connection != null && !connection.isClosed()) {
                    connection.close();
                    logger.info("Database connection closed successfully.");
                }
            } catch (SQLException e) {
                logger.error("Error closing connection: ", e);
            }
        }
    }
}
