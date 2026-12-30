package com.example.order.order.adapter.rest;

import com.example.order.order.application.StockGateway;
import com.example.order.common.Protocol;
import org.springframework.web.client.RestClient;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

/** Считаем фактические байты JSON до десериализации. */
@Component
public record RestStockGateway(RestClient client, ObjectMapper mapper) implements StockGateway {
    public Protocol protocol() { return Protocol.REST; }

    public Reply check(String id, int quantity) {
        byte[] body = client.get().uri("/stock/{id}?quantity={n}", id, quantity)
                .retrieve().body(byte[].class);
        return new Reply(mapper.readTree(body).get("available").asBoolean(), body.length);
    }
}
