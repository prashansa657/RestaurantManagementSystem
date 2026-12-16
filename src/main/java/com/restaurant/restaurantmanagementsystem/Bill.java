package com.restaurant.restaurantmanagementsystem;

public class Bill {

    private String customerName;
    private double totalAmount;

    public Bill(String customerName, double totalAmount) {
        this.customerName = customerName;
        this.totalAmount = totalAmount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}