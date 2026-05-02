package com.church.holygather.repository;

import com.church.holygather.model.Member;
import com.church.holygather.util.DatabaseHelper;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MemberDAO {
    public void addMember(Member member) {
        String sql = "INSERT INTO MEMBERS (uuid, name, church, conference_id, package_type) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseHelper.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, member.getUuid());
            pstmt.setString(2, member.getName());
            pstmt.setString(3, member.getChurch());
            pstmt.setInt(4, member.getConferenceId());
            pstmt.setString(5, member.getPackageType());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Optional<Member> getMemberByUuid(String uuid) {
        String sql = "SELECT * FROM MEMBERS WHERE uuid = ?";
        try (Connection conn = DatabaseHelper.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, uuid);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(Member.builder()
                            .id(rs.getInt("id"))
                            .uuid(rs.getString("uuid"))
                            .name(rs.getString("name"))
                            .church(rs.getString("church"))
                            .conferenceId(rs.getInt("conference_id"))
                            .packageType(rs.getString("package_type"))
                            .build());
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    public List<Member> getMembersByConferenceId(int conferenceId) {
        List<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM MEMBERS WHERE conference_id = ?";
        try (Connection conn = DatabaseHelper.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, conferenceId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(Member.builder()
                            .id(rs.getInt("id"))
                            .uuid(rs.getString("uuid"))
                            .name(rs.getString("name"))
                            .church(rs.getString("church"))
                            .conferenceId(rs.getInt("conference_id"))
                            .packageType(rs.getString("package_type"))
                            .build());
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
