package com.church.holygather.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class DatabaseHelper {
    private static final String BASE_URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "holygatherdb";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Default XAMPP password is empty

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(BASE_URL + DB_NAME, USER, PASSWORD);
    }

    public static void initializeDatabase() {
        try (Connection conn = DriverManager.getConnection(BASE_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {
            
            // Create database if not exists
            stmt.execute("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
            stmt.execute("USE " + DB_NAME);

            // Users Table for Authentication
            stmt.execute("CREATE TABLE IF NOT EXISTS USERS (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "username VARCHAR(50) UNIQUE NOT NULL," +
                    "password VARCHAR(255) NOT NULL," +
                    "role VARCHAR(20) NOT NULL" +
                    ") ENGINE=InnoDB");

            // Seed SuperUser if not exists
            try (ResultSet rs = stmt.executeQuery("SELECT 1 FROM USERS WHERE username = 'joan'")) {
                if (!rs.next()) {
                    stmt.execute("INSERT INTO USERS (username, password, role) VALUES ('joan', 'pass123', 'SUPERUSER')");
                }
            }

            // Conferences Table
            stmt.execute("CREATE TABLE IF NOT EXISTS CONFERENCES (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "name VARCHAR(255) NOT NULL," +
                    "venue VARCHAR(255)," +
                    "capacity INT," +
                    "start_date DATE," +
                    "duration_days INT," +
                    "price_reg DECIMAL(10,2)," +
                    "price_hotel DECIMAL(10,2)," +
                    "price_food DECIMAL(10,2)" +
                    ") ENGINE=InnoDB");

            // Members Table
            stmt.execute("CREATE TABLE IF NOT EXISTS MEMBERS (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "uuid VARCHAR(36) UNIQUE NOT NULL," +
                    "name VARCHAR(255) NOT NULL," +
                    "church VARCHAR(255)," +
                    "conference_id INT," +
                    "package_type VARCHAR(50)," +
                    "FOREIGN KEY (conference_id) REFERENCES CONFERENCES(id)" +
                    ") ENGINE=InnoDB");

            // Meal Tracking Table
            stmt.execute("CREATE TABLE IF NOT EXISTS MEAL_TRACKER (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "member_id INT," +
                    "meal_type VARCHAR(20)," +
                    "day_number INT," +
                    "consumed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "UNIQUE(member_id, meal_type, day_number)," +
                    "FOREIGN KEY (member_id) REFERENCES MEMBERS(id)" +
                    ") ENGINE=InnoDB");
        } catch (SQLException e) {
            System.err.println("Ensure XAMPP MySQL is running!");
            e.printStackTrace();
        }
    }
}
