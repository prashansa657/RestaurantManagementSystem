package com.restaurant.restaurantmanagementsystem;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class BillingController {

    @FXML
    private TextField customerNameField;

    @FXML
    private Label totalLabel;

    @FXML
    private void generateBill() {

        String customer = customerNameField.getText();

        if (customer.isEmpty()) {
            showMessage("Please enter a customer name.");
            return;
        }

        double total = 0;

        for (Order order : OrderController.orderList) {
            if (order.getCustomerName().equalsIgnoreCase(customer)) {
                total += order.getTotalPrice();
            }
        }

        total = Math.round(total * 100.0) / 100.0;

        totalLabel.setText("Total Amount: " + total);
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