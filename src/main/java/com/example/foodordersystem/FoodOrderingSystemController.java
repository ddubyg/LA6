package com.example.foodordersystem;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;

public class FoodOrderingSystemController {

    @FXML private CheckBox cPizza;
    @FXML private CheckBox cBurger;
    @FXML private CheckBox cFries;
    @FXML private CheckBox cSoftDrinks;
    @FXML private CheckBox cTea;
    @FXML private CheckBox cSundae;

    @FXML private RadioButton rb5;
    @FXML private RadioButton rb10;
    @FXML private RadioButton rb15;
    @FXML private RadioButton rbNone;

    @FXML
    public void initialize() {
        ToggleGroup group = new ToggleGroup();
        rb5.setToggleGroup(group);
        rb10.setToggleGroup(group);
        rb15.setToggleGroup(group);
        rbNone.setToggleGroup(group);
    }

    @FXML
    private void handleOrder() {
        double total = 0;

        if (cPizza.isSelected()) total += 100;
        if (cBurger.isSelected()) total += 80;
        if (cFries.isSelected()) total += 65;
        if (cSoftDrinks.isSelected()) total += 55;
        if (cTea.isSelected()) total += 50;
        if (cSundae.isSelected()) total += 40;

        if (rb5.isSelected()) total *= 0.95;
        else if (rb10.isSelected()) total *= 0.90;
        else if (rb15.isSelected()) total *= 0.85;

        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Total Price");
        alert.setHeaderText(null);
        alert.setContentText("The total price is Php " + String.format("%.2f", total));
        alert.showAndWait();
    }
}