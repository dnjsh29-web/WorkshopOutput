package com.example.inventory.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.StackPane;

public class MainController {
    @FXML private StackPane contentPane;
    @FXML private Button productsBtn;
    @FXML private Button reportsBtn;

    @FXML
    public void initialize() {
        showProducts();
    }

    @FXML
    private void showProducts() {
        setActive(productsBtn);
        loadIntoContent("/com/example/inventory/products-view.fxml");
    }

    @FXML
    private void showReports() {
        setActive(reportsBtn);
        loadIntoContent("/com/example/inventory/reports-view.fxml");
    }

    private void setActive(Button activeButton) {
        productsBtn.getStyleClass().remove("nav-btn-active");
        reportsBtn.getStyleClass().remove("nav-btn-active");
        if (!activeButton.getStyleClass().contains("nav-btn-active")) {
            activeButton.getStyleClass().add("nav-btn-active");
        }
    }

    private void loadIntoContent(String resourcePath) {
        try {
            Node view = FXMLLoader.load(MainController.class.getResource(resourcePath));
            contentPane.getChildren().setAll(view);
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK);
            alert.setHeaderText(null);
            alert.setTitle("Load failed");
            alert.showAndWait();
        }
    }
}
