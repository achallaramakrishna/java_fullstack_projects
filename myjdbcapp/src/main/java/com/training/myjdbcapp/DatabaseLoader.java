package com.training.myjdbcapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseLoader {

    private static final String URL = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";
    private static final String USERNAME = "sa";
    private static final String PASSWORD = "";

    public static void loadDatabase() {
        try {
            Class.forName("org.h2.Driver");

            try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                 Statement statement = connection.createStatement()) {

                // Drop tables if already exist
                statement.executeUpdate("DROP TABLE IF EXISTS br_users");
                statement.executeUpdate("DROP TABLE IF EXISTS br_profiles");

                // Create br_profiles table
                statement.executeUpdate(
                    "CREATE TABLE br_profiles ("
                    + "profile_id INT PRIMARY KEY AUTO_INCREMENT, "
                    + "profile_name VARCHAR(50) NOT NULL)"
                );

                // Create br_users table
                statement.executeUpdate(
                    "CREATE TABLE br_users ("
                    + "user_id INT PRIMARY KEY AUTO_INCREMENT, "
                    + "user_name VARCHAR(50) NOT NULL, "
                    + "first_name VARCHAR(50) NOT NULL, "
                    + "last_name VARCHAR(50) NOT NULL, "
                    + "email VARCHAR(50) NOT NULL, "
                    + "mobile VARCHAR(12) NOT NULL, "
                    + "profile_id INT NOT NULL, "
                    + "FOREIGN KEY (profile_id) REFERENCES br_profiles(profile_id))"
                );

                // Alter table
                statement.executeUpdate(
                    "ALTER TABLE br_users ADD COLUMN user_pwd VARCHAR(50) NOT NULL"
                );

                // Insert profiles
                statement.executeUpdate("INSERT INTO br_profiles (profile_name) VALUES ('SUPER_ADMIN')");
                statement.executeUpdate("INSERT INTO br_profiles (profile_name) VALUES ('ADMIN')");
                statement.executeUpdate("INSERT INTO br_profiles (profile_name) VALUES ('MENTOR')");
                statement.executeUpdate("INSERT INTO br_profiles (profile_name) VALUES ('PARENT')");
                statement.executeUpdate("INSERT INTO br_profiles (profile_name) VALUES ('STUDENT')");

                // Insert user
                statement.executeUpdate(
                    "INSERT INTO br_users "
                    + "(user_name, first_name, last_name, user_pwd, email, mobile, profile_id) "
                    + "VALUES "
                    + "('rama', 'rama', 'achalla', 'rama123', 'rama@gmail.com', '94949444', 1)"
                );

                System.out.println("In-memory H2 database loaded successfully.");
            }

        } catch (ClassNotFoundException e) {
            System.out.println("H2 Driver class not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Error while loading database.");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("org.h2.Driver");
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}