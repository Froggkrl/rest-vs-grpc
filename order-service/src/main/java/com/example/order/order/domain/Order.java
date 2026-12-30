package com.example.order.order.domain;

public record Order(String id, String productId, int quantity, OrderStatus status) {}
