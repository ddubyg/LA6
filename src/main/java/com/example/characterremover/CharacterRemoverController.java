package com.example.characterremover;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;

public class CharacterRemoverController {

    @FXML private CheckBox vowelCheckbox;
    @FXML private CheckBox consonantCheckbox;
    @FXML private CheckBox numberCheckbox;
    @FXML private Label textLabel;

    private final String originalText = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    @FXML
    private void handleRemove() {
        String text = originalText;

        if (vowelCheckbox.isSelected()) {
            text = text.replaceAll("[AEIOU]", "");
        }

        if (consonantCheckbox.isSelected()) {
            text = text.replaceAll("[BCDFGHJKLMNPQRSTVWXYZ]", "");
        }

        if (numberCheckbox.isSelected()) {
            text = text.replaceAll("[0-9]", "");
        }

        textLabel.setText(text);
    }

    @FXML
    private void handleRestore() {
        textLabel.setText(originalText);
    }
}