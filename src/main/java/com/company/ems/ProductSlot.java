package com.company.ems;

public class ProductSlot {
    private final Product product;
    private int quantity;

    public ProductSlot(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("product must not be null");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("quantity must be >= 0");
        }
        this.product = product;
        this.quantity = quantity;
    }

    public boolean isAvailable() {
        return quantity > 0;
    }

    public double getPrice() {
        return product.getPrice();
    }

    public Product dispense() {
        if (!isAvailable()) {
            return null;
        }
        quantity--;
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public Product getProduct() {
        return product;
    }
}

