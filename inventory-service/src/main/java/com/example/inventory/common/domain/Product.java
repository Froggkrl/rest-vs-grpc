package com.example.inventory.common.domain;

/** Товар на складе. */
public record Product(String id, String name, int quantity) {
    public Product {
        if (quantity < 0) throw new IllegalArgumentException("quantity < 0");
    }
}
