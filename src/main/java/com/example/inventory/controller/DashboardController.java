package com.example.inventory.controller;

import com.example.inventory.model.Product;
import com.example.inventory.repository.ProductRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class DashboardController {
    @FXML private TextField idField;
    @FXML private TextField skuField;
    @FXML private TextField nameField;
    @FXML private TextField quantityField;
    @FXML private TextField priceField;
    @FXML private Label itemCountLabel;
    @FXML private TableView<Product> productTable;
    @FXML private TableColumn<Product, Integer> idColumn;
    @FXML private TableColumn<Product, String> skuColumn;
    @FXML private TableColumn<Product, String> nameColumn;
    @FXML private TableColumn<Product, Integer> quantityColumn;
    @FXML private TableColumn<Product, Double> priceColumn;

    private final ProductRepository repository = new ProductRepository();
    private final ObservableList<Product> products = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        skuColumn.setCellValueFactory(new PropertyValueFactory<>("sku"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        productTable.setItems(products);
        productTable.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, selected) -> fillForm(selected));
        refresh();
    }

    @FXML
    private void handleAdd() {
        if (!validate(false)) {
            return;
        }
        try {
            repository.insert(buildProduct(false));
            clearForm();
            refresh();
        } catch (Exception e) {
            showError("Insert failed", e.getMessage());
        }
    }

    @FXML
    private void handleUpdate() {
        if (!validate(true)) {
            return;
        }
        try {
            repository.update(buildProduct(true));
            clearForm();
            refresh();
        } catch (Exception e) {
            showError("Update failed", e.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        Product selected = productTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("No selection", "Select a row to delete.");
            return;
        }
        try {
            repository.delete(selected.getId());
            clearForm();
            refresh();
        } catch (Exception e) {
            showError("Delete failed", e.getMessage());
        }
    }

    @FXML
    private void handleRefresh() {
        refresh();
    }

    @FXML
    private void handleClear() {
        clearForm();
    }

    private void refresh() {
        try {
            products.setAll(repository.findAll());
            itemCountLabel.setText("Items: " + products.size());
        } catch (Exception e) {
            showError("Load failed", e.getMessage());
        }
    }

    private Product buildProduct(boolean includeId) {
        Product product = new Product();
        if (includeId) {
            product.setId(Integer.parseInt(idField.getText().trim()));
        }
        product.setSku(skuField.getText().trim());
        product.setName(nameField.getText().trim());
        product.setQuantity(Integer.parseInt(quantityField.getText().trim()));
        product.setUnitPrice(Double.parseDouble(priceField.getText().trim()));
        return product;
    }

    private boolean validate(boolean requireId) {
        if (requireId && idField.getText().trim().isEmpty()) {
            showError("Missing ID", "Select a product first.");
            return false;
        }
        if (skuField.getText().trim().isEmpty() || nameField.getText().trim().isEmpty()
                || quantityField.getText().trim().isEmpty() || priceField.getText().trim().isEmpty()) {
            showError("Missing fields", "SKU, name, quantity, and price are required.");
            return false;
        }
        try {
            Integer.parseInt(quantityField.getText().trim());
            Double.parseDouble(priceField.getText().trim());
            if (requireId) {
                Integer.parseInt(idField.getText().trim());
            }
        } catch (NumberFormatException e) {
            showError("Invalid number", "Quantity must be an integer and price must be numeric.");
            return false;
        }
        return true;
    }

    private void fillForm(Product product) {
        if (product == null) {
            return;
        }
        idField.setText(String.valueOf(product.getId()));
        skuField.setText(product.getSku());
        nameField.setText(product.getName());
        quantityField.setText(String.valueOf(product.getQuantity()));
        priceField.setText(String.valueOf(product.getUnitPrice()));
    }

    private void clearForm() {
        idField.clear();
        skuField.clear();
        nameField.clear();
        quantityField.clear();
        priceField.clear();
        productTable.getSelectionModel().clearSelection();
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message, ButtonType.OK);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}
