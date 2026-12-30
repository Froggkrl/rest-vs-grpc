package com.example.order.order.application;

import com.example.order.common.Protocol;

/** Проверка наличия и размер тела ответа без транспортных заголовков. */
public interface StockGateway {
    Protocol protocol();
    Reply check(String productId, int quantity);

    default boolean isAvailable(String productId, int quantity) {
        return check(productId, quantity).available();
    }

    record Reply(boolean available, int payloadBytes) {}
}
