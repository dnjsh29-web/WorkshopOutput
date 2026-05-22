package com.example.inventory.factory;

import com.example.inventory.controller.LoginController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public final class InventoryWindowFactory {
    private static final String THEME_PATH = "/com/example/inventory/inventory-theme.css";

    private InventoryWindowFactory() {
    }

    public static Scene createLoginScene(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(InventoryWindowFactory.class.getResource("/com/example/inventory/inventory-login-view.fxml"));
        Scene scene = new Scene(loader.load(), 460, 320);
        scene.getStylesheets().add(InventoryWindowFactory.class.getResource(THEME_PATH).toExternalForm());
        LoginController controller = loader.getController();
        controller.setStage(stage);
        return scene;
    }

    public static Scene createMainScene() throws Exception {
        FXMLLoader loader = new FXMLLoader(InventoryWindowFactory.class.getResource("/com/example/inventory/main-view.fxml"));
        Scene scene = new Scene(loader.load(), 1120, 700);
        scene.getStylesheets().add(InventoryWindowFactory.class.getResource(THEME_PATH).toExternalForm());
        return scene;
    }
}
