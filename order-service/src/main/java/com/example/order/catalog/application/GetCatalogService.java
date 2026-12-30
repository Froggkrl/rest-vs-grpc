package com.example.order.catalog.application;

import com.example.order.catalog.domain.CatalogItem;
import com.example.order.common.Protocol;
import java.util.List;

public record GetCatalogService(List<CatalogGateway> gateways) implements GetCatalogUseCase {
    public List<CatalogItem> get(Protocol protocol) {
        return gateways.stream().filter(g -> g.protocol() == protocol).findFirst().orElseThrow().fetchAll();
    }
}
