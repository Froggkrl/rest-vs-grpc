package com.example.order.order.adapter.web;

import com.example.order.order.application.CreateOrderUseCase;
import com.example.order.order.domain.Order;
import com.example.order.common.Protocol;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

@RestController
public record OrderController(CreateOrderUseCase service) {
    @PostMapping("/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public Order create(@RequestParam String protocol, @RequestBody CreateOrderRequest request) {
        return service.create(request.productId(), request.quantity(), Protocol.parse(protocol));
    }
}
