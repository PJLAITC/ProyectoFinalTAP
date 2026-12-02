module com.example.proyectofinal {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.proyectofinal.controller to javafx.fxml;
    opens com.example.proyectofinal.model to javafx.base;

    exports com.example.proyectofinal.view;
}