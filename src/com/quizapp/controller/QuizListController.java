package com.quizapp.controller;

import com.quizapp.dao.QuizDAO;
import com.quizapp.model.Quiz;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.Alert;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.Node;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class QuizListController {
    @FXML private ListView<Quiz> quizList;

    @FXML
    public void initialize() {
        try {
            List<Quiz> quizzes = QuizDAO.getAllQuizzes();
            quizList.setItems(FXCollections.observableArrayList(quizzes));
        } catch (SQLException ex) {
            showError(ex.getMessage());
        }
        quizList.setCellFactory(lv -> new javafx.scene.control.ListCell<Quiz>() {
            @Override protected void updateItem(Quiz item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item==null ? null : item.getTitle());
            }
        });
    }

    public void takeSelectedQuiz(ActionEvent event) {
        Quiz q = quizList.getSelectionModel().getSelectedItem();
        if (q==null) { showError("Select a quiz first."); return; }
        // For brevity, not loading full quiz UI. Show placeholder.
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/fxml/quiz_placeholder.fxml"));
            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
            stage.getScene().setRoot(root);
        } catch (IOException e) {
            showError(e.getMessage());
        }
    }

    public void openLeaderboard(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/fxml/leaderboard.fxml"));
            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
            stage.getScene().setRoot(root);
        } catch (IOException e) {
            showError(e.getMessage());
        }
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg);
        a.showAndWait();
    }
}
