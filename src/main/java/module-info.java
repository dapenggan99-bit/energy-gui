module com.example.energygui {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.energygui to javafx.fxml;
    exports com.example.energygui;
}