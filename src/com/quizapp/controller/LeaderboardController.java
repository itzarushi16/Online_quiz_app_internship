package com.quizapp.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.Label;
import javafx.collections.FXCollections;
import javafx.scene.control.ListCell;

import java.sql.*;
import com.quizapp.util.DBUtil;

public class LeaderboardController {
    @FXML public void backToList(javafx.event.ActionEvent event) throws java.io.IOException {
        javafx.scene.Parent root = javafx.fxml.FXMLLoader.load(getClass().getResource("/fxml/quiz_list.fxml"));
        javafx.stage.Stage stage = (javafx.stage.Stage)((javafx.scene.Node)event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(root);
    }

    @FXML private ListView<String> lbList;

    @FXML
    public void initialize() {
        try (Connection conn = DBUtil.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT quiz_id, quiz_title, username, total_score FROM leaderboard_view")) {
            java.util.List<String> rows = new java.util.ArrayList<>();
            while (rs.next()) {
                rows.add(rs.getString("quiz_title") + " - " + rs.getString("username") + " : " + rs.getInt("total_score"));
            }
            lbList.setItems(FXCollections.observableArrayList(rows));
        } catch (Exception ex) {
            lbList.setItems(FXCollections.observableArrayList("Error: " + ex.getMessage()));
        }
        lbList.setCellFactory(lv -> new ListCell<String>() {
            @Override protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item==null ? null : item);
            }
        });
    }
}
