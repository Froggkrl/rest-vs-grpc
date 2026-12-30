package com.example.order.order.application;

import com.example.order.order.domain.*;
import com.example.order.common.Protocol;
import java.util.*;

public record CreateOrderService(List<StockGateway> gateways, OrderRepository repository)
        implements CreateOrderUseCase {
    public Order create(String productId, int quantity, Protocol protocol) {
        if (productId == null || !productId.matches("[a-zA-Z0-9_-]+"))
            throw new IllegalArgumentException("Invalid productId");
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be positive");

        var gateway = gateways.stream().filter(g -> g.protocol() == protocol).findFirst().orElseThrow();
        var status = gateway.isAvailable(productId, quantity)
                ? OrderStatus.CONFIRMED : OrderStatus.REJECTED;
        return repository.save(new Order(UUID.randomUUID().toString(), productId, quantity, status));
    }
}
