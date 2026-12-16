package com.restaurant.restaurantmanagementsystem;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.event.ActionEvent;

public class CustomerController {
    @FXML
    private TextField customerNameField;

    @FXML
    private TextField phoneField;

    @FXML
    private TextField emailField;
    @FXML
    private TableView<Customer> customerTable;

    @FXML
    private TableColumn<Customer, String> nameColumn;

    @FXML
    private TableColumn<Customer, String> phoneColumn;

    @FXML
    private TableColumn<Customer, String> emailColumn;

    private ObservableList<Customer> customerList =
            FXCollections.observableArrayList();
    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        phoneColumn.setCellValueFactory(
                new PropertyValueFactory<>("phone"));

        emailColumn.setCellValueFactory(
                new PropertyValueFactory<>("email"));

        customerTable.setItems(customerList);
        customerTable.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        customerNameField.setText(newValue.getName());
                        phoneField.setText(newValue.getPhone());
                        emailField.setText(newValue.getEmail());
                    }
                }
        );
    }
    @FXML
    private void addCustomer() {
        String name = customerNameField.getText();
        String phone = phoneField.getText();
        String email = emailField.getText();

        if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please fill all customer details.");
            alert.show();
            return;
        }

        Customer customer = new Customer(name, phone, email);
        customerList.add(customer);

        customerNameField.clear();
        phoneField.clear();
        emailField.clear();
    }

    @FXML
    private void updateCustomer() {
        Customer selectedCustomer =
                customerTable.getSelectionModel().getSelectedItem();

        if (selectedCustomer == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please select a customer first.");
            alert.show();
            return;
        }

        selectedCustomer.setName(customerNameField.getText());
        selectedCustomer.setPhone(phoneField.getText());
        selectedCustomer.setEmail(emailField.getText());

        customerTable.refresh();
    }
    @FXML
    private void deleteCustomer() {
        Customer selectedCustomer =
                customerTable.getSelectionModel().getSelectedItem();

        if (selectedCustomer == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please select a customer first.");
            alert.show();
            return;
        }

        customerList.remove(selectedCustomer);

        customerNameField.clear();
        phoneField.clear();
        emailField.clear();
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
}