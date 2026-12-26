package com.mobile.FileReaders;

import java.sql.*;

public class DatabaseTest {

    public static void main(String[] args) throws Exception {

        String url = "jdbc:oracle:thin:@//localhost:1521/FREEPDB1";

        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        try (Connection connection = DriverManager.getConnection(url, "hussain", "Areef@1234567A");

             PreparedStatement statement = connection.prepareStatement("SELECT * FROM emp WHERE employee_id = 101")) {

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {
                    System.out.println("Employee: " + result.getString("employee_name"));
                    System.out.println(
                            result.getInt("employee_id") + " - " + result.getString("employee_name"));
                }
            }
        }
    }
}
