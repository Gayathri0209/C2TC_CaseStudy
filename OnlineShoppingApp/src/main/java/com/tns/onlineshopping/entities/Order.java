package com.tns.onlineshopping.entities;

import java.util.List;

public class Order {
    private final int orderId;
    private final int customerId;
    private final List<ProductQuantityPair> items;
    private String status; // Pending, Completed, Delivered, Cancelled

    public Order(int orderId, int customerId, List<ProductQuantityPair> items, String status) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = items;
        this.status = status;
    }

    public int getOrderId() { return orderId; }
    public int getCustomerId() { return customerId; }
    public List<ProductQuantityPair> getItems() { return items; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
