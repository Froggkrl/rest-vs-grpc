package com.example.order.catalog.adapter.grpc;

import com.example.order.catalog.application.CatalogGateway;
import com.example.order.catalog.domain.CatalogItem;
import com.example.order.common.Protocol;
import org.springframework.stereotype.Component;
import com.example.proto.catalog.*;
import io.grpc.ManagedChannel;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Component
public record GrpcCatalogGateway(ManagedChannel channel) implements CatalogGateway {
    public Protocol protocol() { return Protocol.GRPC; }

    /** Внешний HTTP API возвращает массив после завершения потока. */
    public List<CatalogItem> fetchAll() {
        var stream = CatalogServiceGrpc.newBlockingStub(channel).withDeadlineAfter(3, TimeUnit.SECONDS)
                .listProducts(ListProductsRequest.getDefaultInstance());
        var items = new ArrayList<CatalogItem>();
        stream.forEachRemaining(p -> items.add(new CatalogItem(p.getId(), p.getName(), p.getQuantity())));
        return items;
    }
}
