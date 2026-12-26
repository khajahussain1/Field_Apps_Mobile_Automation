package com.mobile.FileReaders;

import org.testng.annotations.Test;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseTest_1 {

    private Connection con = null;
    private Statement st = null;
    private String url = "jdbc:oracle:thin:@//localhost:1521/FREEPDB1";
    private ResultSet rs=null;
    private String username = System.getenv("DB_USER");
    private String password = System.getenv("DB_PASSWORD");

    @Test
    public void readFile() {
        try {
            // Load Oracle JDBC Driver
            Class.forName("oracle.jdbc.OracleDriver");

            // Establish database connection
            con = DriverManager.getConnection(url, "hussain", "Areef@1234567A");
            st = con.createStatement();
            rs = st.executeQuery("SELECT *from emp");

            while (rs.next()) {
                System.out.println("employee_name: " + rs.getString("employee_name"));
                System.out.println(rs.getInt("employee_id") + " - " + rs.getString("employee_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
