package com.tns.onlineshopping.services;

import com.tns.onlineshopping.entities.*;
import com.tns.onlineshopping.application.Repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class OrderService {
    private final Repository repo;
    private final ProductService productService;

    public OrderService(Repository repo, ProductService productService) {
        this.repo = repo;
        this.productService = productService;
    }

    public synchronized int createOrder(int customerId, Map<Integer, Integer> items) {
        Customer c = repo.getCustomers().get(customerId);
        if (c == null) return -1;
        // validate stock
        for (Map.Entry<Integer, Integer> e : items.entrySet()) {
            Product p = productService.getProduct(e.getKey());
            if (p == null) return -2;
            if (e.getValue() <= 0) return -3;
            if (p.getStockQuantity() < e.getValue()) return -4;
        }
        // reduce stock and create order
        List<ProductQuantityPair> pqpList = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : items.entrySet()) {
            Product p = productService.getProduct(e.getKey());
            productService.updateStock(p.getProductId(), -e.getValue());
            pqpList.add(new ProductQuantityPair(p.getProductId(), p.getName(), p.getPrice(), e.getValue()));
        }
        int orderId = repo.getNextOrderIdAndIncrement();
        Order order = new Order(orderId, customerId, pqpList, "Pending");
        repo.getOrders().put(orderId, order);
        c.getOrders().add(order);
        c.getShoppingCart().clear();
        return orderId;
    }

    public List<Order> listOrdersForCustomer(int customerId) {
        Customer c = repo.getCustomers().get(customerId);
        if (c == null) return new ArrayList<>();
        return c.getOrders();
    }

    public Collection<Order> listAllOrders() {
        return repo.getOrders().values();
    }

    public boolean updateOrderStatus(int orderId, String newStatus) {
        Order o = repo.getOrders().get(orderId);
        if (o == null) return false;
        if (!(newStatus.equals("Completed") || newStatus.equals("Delivered") || newStatus.equals("Cancelled") || newStatus.equals("Pending")))
            return false;

        if (newStatus.equals("Cancelled") && !o.getStatus().equals("Cancelled")) {
            // restore stock
            for (ProductQuantityPair pqp : o.getItems()) {
                productService.updateStock(pqp.getProductId(), pqp.getQuantity());
            }
        }
        o.setStatus(newStatus);
        return true;
    }
}
