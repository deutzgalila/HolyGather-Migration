package com.church.holygather.repository;

import com.church.holygather.model.Conference;
import com.church.holygather.util.DatabaseHelper;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConferenceDAO {
    public void addConference(Conference conf) {
        String sql = "INSERT INTO CONFERENCES (name, venue, capacity, start_date, duration_days, price_reg, price_hotel, price_food) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseHelper.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, conf.getName());
            pstmt.setString(2, conf.getVenue());
            pstmt.setInt(3, conf.getCapacity());
            pstmt.setDate(4, Date.valueOf(conf.getStartDate()));
            pstmt.setInt(5, conf.getDurationDays());
            pstmt.setBigDecimal(6, conf.getPriceReg());
            pstmt.setBigDecimal(7, conf.getPriceHotel());
            pstmt.setBigDecimal(8, conf.getPriceFood());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Conference> getAllConferences() {
        List<Conference> list = new ArrayList<>();
        String sql = "SELECT * FROM CONFERENCES";
        try (Connection conn = DatabaseHelper.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(Conference.builder()
                        .id(rs.getInt("id"))
                        .name(rs.getString("name"))
                        .venue(rs.getString("venue"))
                        .capacity(rs.getInt("capacity"))
                        .startDate(rs.getDate("start_date").toLocalDate())
                        .durationDays(rs.getInt("duration_days"))
                        .priceReg(rs.getBigDecimal("price_reg"))
                        .priceHotel(rs.getBigDecimal("price_hotel"))
                        .priceFood(rs.getBigDecimal("price_food"))
                        .build());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
