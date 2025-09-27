package com.jobportal.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/job_portal";
    private static final String USER = "root";
    private static final String PASS = "2025";
    
    static {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL JDBC Driver Registered!");
        } catch (ClassNotFoundException e) {
            // Fail fast by throwing a runtime exception
            throw new RuntimeException("MySQL JDBC Driver not found. Please add it to your classpath.", e);
        }
    }
    
    public static Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Database connection established successfully!");
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            e.printStackTrace();
        }
        return conn;
    }
    
    // Added testConnection method so RegisterServlet can call it
    public static void testConnection() {
        Connection testConn = getConnection();
        if (testConn != null) {
            System.out.println("Database connection test: SUCCESS");
            try {
                testConn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            System.err.println("Database connection test: FAILED");
        }
    }
}
