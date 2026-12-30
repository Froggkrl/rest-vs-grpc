package com.example.inventory.catalog.adapter.grpc;

import com.example.proto.catalog.*;
import org.springframework.stereotype.Component;
import io.grpc.stub.StreamObserver;
import com.example.inventory.catalog.application.ListProductsUseCase;

@Component
public class CatalogGrpcService extends CatalogServiceGrpc.CatalogServiceImplBase {
    private final ListProductsUseCase service;

    public CatalogGrpcService(ListProductsUseCase service) { this.service = service; }

    /** Каждый товар отправляется отдельным сообщением одного RPC. */
    @Override
    public void listProducts(ListProductsRequest request, StreamObserver<ProductMessage> out) {
        for (var p : service.list()) {
            out.onNext(ProductMessage.newBuilder().setId(p.id()).setName(p.name())
                    .setQuantity(p.quantity()).build());
        }
        out.onCompleted();
    }
}
