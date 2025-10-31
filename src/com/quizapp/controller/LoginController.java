package com.quizapp.controller;

import com.quizapp.dao.UserDAO;
import com.quizapp.model.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

import java.io.IOException;
import java.sql.SQLException;

public class LoginController {
    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private Label lblMessage;

    @FXML
    public void handleLogin(ActionEvent event) {
        try {
            User user = UserDAO.login(txtUsername.getText().trim(), txtPassword.getText());
            if (user != null) {
                // load main quiz list UI (simple replacement)
                Parent root = FXMLLoader.load(getClass().getResource("/fxml/quiz_list.fxml"));
                Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
                stage.getScene().setRoot(root);
            } else {
                lblMessage.setText("Invalid credentials");
            }
        } catch (SQLException | IOException ex) {
            lblMessage.setText("Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    @FXML
    public void handleRegister(ActionEvent event) {
        try {
            boolean ok = UserDAO.register(txtUsername.getText().trim(), txtPassword.getText());
            if (ok) lblMessage.setText("Registered successfully. Please Login.");
            else lblMessage.setText("Registration failed.");
        } catch (SQLException ex) {
            lblMessage.setText("Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
