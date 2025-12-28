package com.tns.onlineshopping.services;

import com.tns.onlineshopping.entities.Customer;
import com.tns.onlineshopping.entities.Product;
import com.tns.onlineshopping.application.Repository;

import java.util.Collection;

public class CustomerService {

    private final Repository repo;
    private final ProductService productService;

    public CustomerService(Repository repo, ProductService productService) {
        this.repo = repo;
        this.productService = productService;
    }

    public boolean createCustomer(Customer c) {
        if (repo.getCustomers().containsKey(c.getUserId())) return false;
        repo.getCustomers().put(c.getUserId(), c);
        return true;
    }

    public Collection<Customer> listCustomers() {
        return repo.getCustomers().values();
    }

    public Customer getCustomer(int id) {
        return repo.getCustomers().get(id);
    }

    public boolean addToCart(int customerId, int productId, int qty) {
        Customer c = repo.getCustomers().get(customerId);
        Product p = productService.getProduct(productId);

        if (c == null || p == null) return false;
        if (qty <= 0) return false;

        c.getShoppingCart().addProduct(productId, qty);
        return true;
    }
}

