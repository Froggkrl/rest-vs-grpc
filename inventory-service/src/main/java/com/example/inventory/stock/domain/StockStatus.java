package com.example.inventory.stock.domain;

/** Результат проверки наличия. */
public record StockStatus(String productId, int availableQuantity, boolean available) {}
