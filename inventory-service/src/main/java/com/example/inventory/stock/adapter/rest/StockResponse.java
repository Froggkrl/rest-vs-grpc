package com.example.inventory.stock.adapter.rest;


public record StockResponse(String productId, int availableQuantity, boolean available) {}
