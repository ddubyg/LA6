module com.example.la6 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.characterremover to javafx.fxml;
    exports com.example.characterremover;

    opens com.example.foodordersystem to javafx.fxml;
    exports com.example.foodordersystem;

    opens com.example.passwordvalidator to javafx.fxml;
    exports com.example.passwordvalidator;
}