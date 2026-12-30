package com.example.order.catalog.adapter.rest;

import com.example.order.catalog.application.CatalogGateway;
import com.example.order.catalog.domain.CatalogItem;
import com.example.order.common.Protocol;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import java.util.List;

@Component
public record RestCatalogGateway(RestClient client) implements CatalogGateway {
    public Protocol protocol() { return Protocol.REST; }

    public List<CatalogItem> fetchAll() {
        return List.of(client.get().uri("/products").retrieve().body(CatalogItem[].class));
    }
}
