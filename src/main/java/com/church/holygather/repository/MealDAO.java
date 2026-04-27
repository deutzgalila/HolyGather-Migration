package com.church.holygather.repository;

import com.church.holygather.util.DatabaseHelper;
import java.sql.*;

public class MealDAO {
    public boolean isMealConsumed(int memberId, String mealType, int dayNumber) {
        String sql = "SELECT 1 FROM MEAL_TRACKER WHERE member_id = ? AND meal_type = ? AND day_number = ?";
        try (Connection conn = DatabaseHelper.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, memberId);
            pstmt.setString(2, mealType);
            pstmt.setInt(3, dayNumber);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void consumeMeal(int memberId, String mealType, int dayNumber) {
        String sql = "INSERT INTO MEAL_TRACKER (member_id, meal_type, day_number) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseHelper.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, memberId);
            pstmt.setString(2, mealType);
            pstmt.setInt(3, dayNumber);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
