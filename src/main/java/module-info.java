module WorkshopOutput {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires io.github.cdimascio.dotenv.java;

    opens com.example.inventory.controller to javafx.fxml;
    opens com.example.inventory.model to javafx.base;
    exports com.example.inventory.app;
}
