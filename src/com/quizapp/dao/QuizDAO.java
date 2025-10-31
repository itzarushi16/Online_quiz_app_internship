package com.quizapp.dao;

import com.quizapp.model.Quiz;
import com.quizapp.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuizDAO {
    public static List<Quiz> getAllQuizzes() throws SQLException {
        String sql = "SELECT id, title, description FROM quizzes";
        List<Quiz> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Quiz(rs.getInt("id"), rs.getString("title"), rs.getString("description")));
            }
        }
        return list;
    }
}
