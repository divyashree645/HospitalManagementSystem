package com.hospital.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/hospital_db"; // your db name
    private static final String USER = "postgres"; // your postgres user
    private static final String PASSWORD = "postgres123"; // your postgres password

    public static Connection getConnection() {
        try {

            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            conn.setAutoCommit(true);

            System.out.println("Connected to PostgreSQL database successfully!");
            return conn;
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
            return null;
        }
    }
}
