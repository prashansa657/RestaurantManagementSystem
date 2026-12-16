module com.restaurant.restaurantmanagementsystem {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.restaurant.restaurantmanagementsystem to javafx.fxml;
    exports com.restaurant.restaurantmanagementsystem;
}