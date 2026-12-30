package com.example.order.order.application;

import com.example.order.common.Protocol;
import com.example.order.order.domain.Order;

public interface CreateOrderUseCase {
    Order create(String productId, int quantity, Protocol protocol);
}
