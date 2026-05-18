package com.training.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = DBConnection.class.getClassLoader()
                .getResourceAsStream("application_dev.properties")) {

            if (input == null) {
                throw new RuntimeException("application.properties file not found in classpath");
            }

            properties.load(input);

            String driver = properties.getProperty("db.driver");
            Class.forName(driver);

        } catch (IOException e) {
            throw new RuntimeException("Error loading application.properties file", e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Database Driver class not found", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        String url = properties.getProperty("db.url");
        String username = properties.getProperty("db.username");
        String password = properties.getProperty("db.password");

        return DriverManager.getConnection(url, username, password);
    }
}