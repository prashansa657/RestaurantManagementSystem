package com.restaurant.restaurantmanagementsystem;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

import java.io.IOException;

public class HelloController {
    @FXML
    private void onOrderManagementClick(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(
                getClass().getResource("order-management.fxml")
        );

        Stage stage = (Stage) ((javafx.scene.Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.setTitle("Order Management");
        stage.show();
    }

    @FXML
    protected void onHelloButtonClick() {
        // Existing welcome action
    }

    @FXML
    private void onMenuManagementClick(ActionEvent event)
            throws IOException {

        Parent root = FXMLLoader.load(
                getClass().getResource("menu-management.fxml")
        );

        Stage stage = (Stage) ((javafx.scene.Node)
                event.getSource()).getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.setTitle("Menu Management");
        stage.show();
    }
    @FXML
    private void onCustomerManagementClick(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(
                getClass().getResource("customer-management.fxml")
        );

        Stage stage = (Stage) ((javafx.scene.Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.setTitle("Customer Management");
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
    @FXML
    private void onBillingClick(ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(
                getClass().getResource("billing-management.fxml")
        );

        Stage stage = (Stage) ((javafx.scene.Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.setTitle("Billing Management");
        stage.show();
    }
}
