package com.university.lms.controller;

import com.university.lms.model.User;
import com.university.lms.service.AuthService;
import com.university.lms.util.UIHelpers;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.Node;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    private AuthService authService;

    public void initialize() {
        authService = new AuthService();
    }

    @FXML
    private void handleLogin(ActionEvent event) {
        String username = usernameField.getText();
        String password = passwordField.getText();

        User user = authService.login(username, password);

        if (user != null) {
            errorLabel.setVisible(false);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setUserData(user); // Pass user to next scene if needed

            if ("ADMIN".equals(user.getRole())) {
                UIHelpers.navigate(stage, "/fxml/AdminDashboard.fxml", "BBAU Admin Dashboard");
            } else {
                UIHelpers.navigate(stage, "/fxml/MemberDashboard.fxml", "BBAU Student Dashboard");
            }
        } else {
            errorLabel.setText("Invalid username or password.");
            errorLabel.setVisible(true);
        }
    }
}
