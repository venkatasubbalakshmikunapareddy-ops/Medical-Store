package com.app.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static Connection con = null;

    public static Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/medical", // DB name
                    "root", // your DB username
                    "root" // your DB password
                );
            }
        } catch (Exception e) {
            e.printStackTrace(); // This prints exact error to Tomcat console
        }
        return con;
    }
}