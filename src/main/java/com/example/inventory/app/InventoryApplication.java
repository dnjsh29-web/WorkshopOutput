package com.example.inventory.app;

import com.example.inventory.factory.InventoryWindowFactory;
import javafx.application.Application;
import javafx.stage.Stage;

public class InventoryApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        stage.setScene(InventoryWindowFactory.createLoginScene(stage));
        stage.setTitle("Inventory Manager Login");
        stage.show();
    }
}
