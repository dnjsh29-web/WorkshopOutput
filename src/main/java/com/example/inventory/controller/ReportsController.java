package com.example.inventory.controller;

import com.example.inventory.model.Product;
import com.example.inventory.repository.ProductRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class ReportsController {
    @FXML private Label totalProductsLabel;
    @FXML private Label totalUnitsLabel;
    @FXML private Label inventoryValueLabel;
    @FXML private TableView<Product> lowStockTable;
    @FXML private TableColumn<Product, String> lowSkuColumn;
    @FXML private TableColumn<Product, String> lowNameColumn;
    @FXML private TableColumn<Product, Integer> lowQtyColumn;

    private final ProductRepository repository = new ProductRepository();

    @FXML
    public void initialize() {
        lowSkuColumn.setCellValueFactory(new PropertyValueFactory<>("sku"));
        lowNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        lowQtyColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        refresh();
    }

    @FXML
    private void refresh() {
        try {
            totalProductsLabel.setText(String.valueOf(repository.countProducts()));
            totalUnitsLabel.setText(String.valueOf(repository.sumUnits()));
            inventoryValueLabel.setText(String.format("%.2f", repository.totalInventoryValue()));
            lowStockTable.setItems(FXCollections.observableArrayList(repository.findLowStock(10)));
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK);
            alert.setHeaderText(null);
            alert.setTitle("Report load failed");
            alert.showAndWait();
        }
    }
}
