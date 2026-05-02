package com.church.holygather.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class DatabaseHelper {
    private static final String DB_PATH = "./data/holygatherdb";
    private static final String BASE_URL = "jdbc:h2:" + DB_PATH + ";AUTO_SERVER=TRUE;MODE=MySQL";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(BASE_URL, USER, PASSWORD);
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            // 1. Create USERS table
            stmt.execute("CREATE TABLE IF NOT EXISTS USERS (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "username VARCHAR(50) UNIQUE NOT NULL," +
                    "password VARCHAR(255) NOT NULL," +
                    "role VARCHAR(50) NOT NULL" +
                    ")");

            // Seed Clean Users
            seedUser(stmt, "joan", "pass123", "ROLE_SUPERADMIN");
            seedUser(stmt, "galila", "pass123", "ROLE_ADMIN");

            // 2. Create CONFERENCES table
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
                    ")");

            // 3. Create MEMBERS table
            stmt.execute("CREATE TABLE IF NOT EXISTS MEMBERS (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "uuid VARCHAR(36) UNIQUE NOT NULL," +
                    "name VARCHAR(255) NOT NULL," +
                    "church VARCHAR(255)," +
                    "conference_id INT," +
                    "package_type VARCHAR(50)," +
                    "FOREIGN KEY (conference_id) REFERENCES CONFERENCES(id)" +
                    ")");

            // 4. Create MEAL_TRACKER table
            stmt.execute("CREATE TABLE IF NOT EXISTS MEAL_TRACKER (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "member_id INT," +
                    "meal_type VARCHAR(20)," +
                    "day_number INT," +
                    "consumed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "UNIQUE(member_id, meal_type, day_number)," +
                    "FOREIGN KEY (member_id) REFERENCES MEMBERS(id)" +
                    ")");
            
            // Seed a starter conference so dropdowns aren't empty
            try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM CONFERENCES")) {
                if (rs.next() && rs.getInt(1) == 0) {
                    stmt.execute("INSERT INTO CONFERENCES (name, venue, capacity, start_date, duration_days, price_reg, price_hotel, price_food) " +
                            "VALUES ('Ladies Ministry 2026', 'Main Hall', 500, '2026-05-01', 3, 500, 1500, 2500)");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void seedUser(Statement stmt, String username, String password, String role) throws SQLException {
        String query = String.format("SELECT 1 FROM USERS WHERE username = '%s'", username);
        try (ResultSet rs = stmt.executeQuery(query)) {
            if (!rs.next()) {
                stmt.execute(String.format("INSERT INTO USERS (username, password, role) VALUES ('%s', '%s', '%s')", 
                                          username, password, role));
            }
        }
    }
}
