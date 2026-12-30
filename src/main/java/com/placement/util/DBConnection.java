package com.placement.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            System.getenv().getOrDefault(
                "PLACEMENT_DB_URL",
                "jdbc:mysql://localhost:3306/placement_management"
            );

    private static final String USER =
            System.getenv().getOrDefault(
                "PLACEMENT_DB_USER",
                "root"
            );

    private static final String PASSWORD =
            System.getenv("PLACEMENT_DB_PASSWORD");

    public static Connection getConnection() throws SQLException {

        if (PASSWORD == null || PASSWORD.isBlank()) {
            throw new SQLException(
                "Database password environment variable is missing!"
            );
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found!", e);
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}