# Restaurant Management System

## 1. Project Overview

The Restaurant Management System is a Java desktop application developed using JavaFX. It provides a graphical user interface to manage basic restaurant operations.
The project was developed as part of the B202 Advanced Programming module using Object-Oriented Programming concepts.

## 2. Technologies Used
Java
JavaFX
FXML
IntelliJ IDEA
Maven

## 3. Main Features

## Menu Management
Add new menu items.
Update existing menu items.
Delete menu items.
Display menu items, categories and prices.

### Customer Management
Add customer details.
Update customer information.
Delete customer records.
Display customer information.

### Order Management
Create customer orders.
Enter customer names, item names and quantities.
Calculate order prices using menu item prices.
Update and delete orders.

### Billing Management
Generate bills using customer names.
Calculate the total amount from customer orders.
Display the final bill amount.

## 4. Project Structure

The application is organised using Java classes and FXML files.

- **Model classes:** Store application data.
- **Controller classes:** Handle user actions and application logic.
- **FXML files:** Define the graphical user interface.

## 5. JavaFX Concepts Used

Stage and Scene
JavaFX controls, including Buttons, Labels and TextFields
VBox layout
Event handling
FXML and controllers
TableView and ObservableList
Input validation and Alert messages

## 6. How to Run the Application

1. Open the project in IntelliJ IDEA.
2. Allow Maven to load the required dependencies.
3. Run the HelloApplication class.
4. Use the home screen to access the different management modules.

## 7. Data Storage
The current application stores data in memory using ObservableList. Data is not permanently saved after the application closes.
