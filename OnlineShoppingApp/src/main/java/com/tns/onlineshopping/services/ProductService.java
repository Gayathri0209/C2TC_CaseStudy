package com.tns.onlineshopping.services;

import com.tns.onlineshopping.entities.Product;
import com.tns.onlineshopping.application.Repository;

import java.util.Collection;

public class ProductService {
    private final Repository repo;

    public ProductService(Repository repo) {
        this.repo = repo;
    }

    public boolean addProduct(Product p) {
        if (repo.getProducts().containsKey(p.getProductId())) return false;
        repo.getProducts().put(p.getProductId(), p);
        return true;
    }

    public boolean removeProduct(int productId) {
        return repo.getProducts().remove(productId) != null;
    }

    public Product getProduct(int productId) {
        return repo.getProducts().get(productId);
    }

    public Collection<Product> listProducts() {
        return repo.getProducts().values();
    }

    public boolean updateStock(int productId, int delta) {
        Product p = repo.getProducts().get(productId);
        if (p == null) return false;
        int newStock = p.getStockQuantity() + delta;
        if (newStock < 0) return false;
        p.setStockQuantity(newStock);
        return true;
    }
}
