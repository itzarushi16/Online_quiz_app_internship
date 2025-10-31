package com.quizapp.dao;

import com.quizapp.model.User;
import com.quizapp.util.DBUtil;
import com.quizapp.util.SecurityUtil;

import java.sql.*;

public class UserDAO {
    public static boolean register(String username, String password) throws SQLException {
        String salt = SecurityUtil.generateSalt();
        String hash = SecurityUtil.hashPassword(password, salt);
        String sql = "INSERT INTO users(username, password_hash, salt, role) VALUES (?, ?, ?, 'user')";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, hash);
            ps.setString(3, salt);
            return ps.executeUpdate() == 1;
        }
    }

    public static User login(String username, String password) throws SQLException {
        String sql = "SELECT id, password_hash, salt, role FROM users WHERE username = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String storedHash = rs.getString("password_hash");
                    String salt = rs.getString("salt");
                    String computed = SecurityUtil.hashPassword(password, salt);
                    if (storedHash.equals(computed)) {
                        return new User(rs.getInt("id"), username, rs.getString("role"));
                    }
                }
            }
        }
        return null;
    }
}
