package com.tns.onlineshopping.entities;

import java.util.LinkedHashMap;
import java.util.Map;

public class ShoppingCart {
    // productId -> quantity
    private final Map<Integer, Integer> items = new LinkedHashMap<>();

    public Map<Integer, Integer> getItems() {
        return items;
    }

    public void addProduct(int productId, int qty) {
        items.put(productId, items.getOrDefault(productId, 0) + qty);
    }

    public void clear() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
