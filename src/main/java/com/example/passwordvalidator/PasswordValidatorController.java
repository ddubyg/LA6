package com.example.passwordvalidator;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

public class PasswordValidatorController {

    @FXML private TextField passwordTextField;
    @FXML private Label statusLabel;

    @FXML
    public void initialize() {
        passwordTextField.textProperty().addListener((obs, oldText, newText) -> validate(newText));
    }

    private void validate(String password) {
        if (password.length() < 8) {
            statusLabel.setText("Password must be 8 characters long");
            statusLabel.setTextFill(Color.RED);
        } else if (!password.matches(".*\\d.*")) {
            statusLabel.setText("Password must contain at least one digit");
            statusLabel.setTextFill(Color.RED);
        } else if (!password.matches(".*[!@#$%^&*()].*")) {
            statusLabel.setText("Password must contain at least one special character");
            statusLabel.setTextFill(Color.RED);
        } else {
            statusLabel.setText("Password is valid");
            statusLabel.setTextFill(Color.GREEN);
        }
    }
}