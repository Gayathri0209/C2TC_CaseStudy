package com.tns.onlineshopping.entities;

public class ProductQuantityPair {
    private final int productId;
    private final String productName;
    private final double priceAtOrder;
    private final int quantity;

    public ProductQuantityPair(int productId, String productName, double priceAtOrder, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.priceAtOrder = priceAtOrder;
        this.quantity = quantity;
    }
    public int getProductId() { return productId; }
    public String getProductName() { return productName; }
    public double getPriceAtOrder() { return priceAtOrder; }
    public int getQuantity() { return quantity; }
}
