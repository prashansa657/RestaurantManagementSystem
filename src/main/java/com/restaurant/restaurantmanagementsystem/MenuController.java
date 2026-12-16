
package com.restaurant.restaurantmanagementsystem;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MenuController {

    @FXML
    private TextField itemNameField;

    @FXML
    private TextField categoryField;

    @FXML
    private TextField priceField;

    @FXML
    private TableView<MenuItem> menuTable;

    @FXML
    private TableColumn<MenuItem, String> nameColumn;

    @FXML
    private TableColumn<MenuItem, String> categoryColumn;

    @FXML
    private TableColumn<MenuItem, Double> priceColumn;

    public static final ObservableList<MenuItem> menuItems =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        categoryColumn.setCellValueFactory(
                new PropertyValueFactory<>("category"));

        priceColumn.setCellValueFactory(
                new PropertyValueFactory<>("price"));

        menuTable.setItems(menuItems);
        menuTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, oldSelection, newSelection) -> {
                    if (newSelection != null) {
                        selectItem();
                    }
                });
    }

    @FXML
    private void addItem() {
        try {
            String name = itemNameField.getText();
            String category = categoryField.getText();
            double price = Double.parseDouble(priceField.getText());

            if (name.isBlank() || category.isBlank() || price <= 0) {
                showAlert("Please enter valid item details.");
                return;
            }

            menuItems.add(new MenuItem(name, category, price));
            clearFields();

        } catch (NumberFormatException e) {
            showAlert("Please enter a valid price.");
        }
    }

    @FXML
    private void deleteItem() {
        MenuItem selected = menuTable.getSelectionModel()
                .getSelectedItem();

        if (selected != null) {
            menuItems.remove(selected);
        } else {
            showAlert("Please select an item to delete.");
        }
    }

    @FXML
    private void updateItem() {
        MenuItem selected = menuTable.getSelectionModel()
                .getSelectedItem();

        if (selected == null) {
            showAlert("Please select an item to update.");
            return;
        }

        try {
            String name = itemNameField.getText();
            String category = categoryField.getText();
            double price = Double.parseDouble(priceField.getText());

            if (name.isBlank() || category.isBlank() || price <= 0) {
                showAlert("Please enter valid item details.");
                return;
            }

            selected.setName(name);
            selected.setCategory(category);
            selected.setPrice(price);

            menuTable.refresh();
            clearFields();

        } catch (NumberFormatException e) {
            showAlert("Please enter a valid price.");
        }
    }

    @FXML
    private void selectItem() {
        MenuItem selected = menuTable.getSelectionModel()
                .getSelectedItem();

        if (selected != null) {
            itemNameField.setText(selected.getName());
            categoryField.setText(selected.getCategory());
            priceField.setText(String.valueOf(selected.getPrice()));
        }
    }

    private void clearFields() {
        itemNameField.clear();
        categoryField.clear();
        priceField.clear();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(message);
        alert.showAndWait();
    }
    @FXML
    private void onBackToHomeClick() throws IOException {

        Parent root = FXMLLoader.load(
                getClass().getResource("hello-view.fxml")
        );

        Stage stage = (Stage) menuTable.getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.setTitle("Restaurant Management System");
        stage.show();
    }
}
