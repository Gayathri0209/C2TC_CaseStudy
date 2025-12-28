package com.tns.onlineshopping.application;

import com.tns.onlineshopping.entities.*;

import java.util.LinkedHashMap;
import java.util.Map;

public class Repository {
    private final Map<Integer, Product> products = new LinkedHashMap<>();
    private final Map<Integer, Customer> customers = new LinkedHashMap<>();
    private final Map<Integer, Admin> admins = new LinkedHashMap<>();
    private final Map<Integer, Order> orders = new LinkedHashMap<>();
    private int nextOrderId = 1;

    public Map<Integer, Product> getProducts() { return products; }
    public Map<Integer, Customer> getCustomers() { return customers; }
    public Map<Integer, Admin> getAdmins() { return admins; }
    public Map<Integer, Order> getOrders() { return orders; }

    public synchronized int getNextOrderIdAndIncrement() {
        return nextOrderId++;
    }
}

