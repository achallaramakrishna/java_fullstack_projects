package com.training.myjdbcapp;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class InMemoryApp3 {

    public static void main(String[] args) {
        try {
            DatabaseLoader.loadDatabase();

            try (Connection connection = DatabaseLoader.getConnection();
                 Statement statement = connection.createStatement();
                 ResultSet rs = statement.executeQuery("SELECT * FROM br_users")) {

                while (rs.next()) {
                    System.out.println(
                        rs.getInt("user_id") + "\t" +
                        rs.getString("user_name") + "\t" +
                        rs.getString("first_name") + "\t" +
                        rs.getString("last_name") + "\t" +
                        rs.getString("user_pwd") + "\t" +
                        rs.getString("email") + "\t" +
                        rs.getString("mobile") + "\t" +
                        rs.getInt("profile_id")
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}