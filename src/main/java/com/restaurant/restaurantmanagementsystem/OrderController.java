package com.restaurant.restaurantmanagementsystem;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class OrderController {

    @FXML private TextField customerNameField;
    @FXML private TextField itemNameField;
    @FXML private TextField quantityField;

    @FXML private TableView<Order> orderTable;
    @FXML private TableColumn<Order, String> customerColumn;
    @FXML private TableColumn<Order, String> itemColumn;
    @FXML private TableColumn<Order, Integer> quantityColumn;
    @FXML private TableColumn<Order, Double> priceColumn;

    public static ObservableList<Order> orderList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        customerColumn.setCellValueFactory(
                new PropertyValueFactory<>("customerName"));
        itemColumn.setCellValueFactory(
                new PropertyValueFactory<>("itemName"));
        quantityColumn.setCellValueFactory(
                new PropertyValueFactory<>("quantity"));
        priceColumn.setCellValueFactory(
                new PropertyValueFactory<>("totalPrice"));

        orderTable.setItems(orderList);
    }


    @FXML
    private void addOrder()

    {
        try {
            String customer = customerNameField.getText();
            String item = itemNameField.getText();
            int quantity = Integer.parseInt(quantityField.getText());

            if (customer.isEmpty() || item.isEmpty() || quantity <= 0) {
                showMessage("Please enter valid order details.");
                return;
            }

            MenuItem selectedItem = null;

            for (MenuItem menuItem : MenuController.menuItems) {
                if (menuItem.getName().equalsIgnoreCase(item)) {
                    selectedItem = menuItem;
                    break;
                }
            }

            if (selectedItem == null) {
                showMessage("Item not found in Menu Management.");
                return;
            }

            double totalPrice = Math.round(selectedItem.getPrice() * quantity * 100.0) / 100.0;

            Order order = new Order(customer, item, quantity, totalPrice);
            orderList.add(order);

            customerNameField.clear();
            itemNameField.clear();
            quantityField.clear();

        }
        catch (NumberFormatException e) {
            showMessage("Please enter a valid quantity.");
        }
    }
        @FXML
        private void updateOrder() {
        Order selected = orderTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showMessage("Please select an order to update.");
            return;
        }

        try {
            String customer = customerNameField.getText();
            String item = itemNameField.getText();
            int quantity = Integer.parseInt(quantityField.getText());

            if (customer.isEmpty() || item.isEmpty() || quantity <= 0) {
                showMessage("Please enter valid order details.");
                return;
            }

            MenuItem selectedItem = null;

            for (MenuItem menuItem : MenuController.menuItems) {
                if (menuItem.getName().equalsIgnoreCase(item)) {
                    selectedItem = menuItem;
                    break;
                }
            }

            if (selectedItem == null) {
                showMessage("Item not found in Menu Management.");
                return;
            }

            selected.setCustomerName(customer);
            selected.setItemName(item);
            selected.setQuantity(quantity);
            selected.setTotalPrice(
                    Math.round(selectedItem.getPrice() * quantity * 100.0) / 100.0
            );

            orderTable.refresh();

        } catch (NumberFormatException e) {
            showMessage("Please enter a valid quantity.");
        }
    }

        @FXML
        private void deleteOrder() {
        Order selected = orderTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showMessage("Please select an order to delete.");
            return;
        }

        orderList.remove(selected);
    }

    @FXML
    private void onBackToHomeClick(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(
                getClass().getResource("hello-view.fxml")
        );

        Stage stage = (Stage) ((javafx.scene.Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.setTitle("Restaurant Management System");
        stage.show();
    }
    private void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(message);
        alert.showAndWait();
    }
}