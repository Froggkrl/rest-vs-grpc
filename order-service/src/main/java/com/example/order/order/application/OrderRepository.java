package com.example.order.order.application;

import com.example.order.order.domain.Order;

public interface OrderRepository {
    Order save(Order order);
}
