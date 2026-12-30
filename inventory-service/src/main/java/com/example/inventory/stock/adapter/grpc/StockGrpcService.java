package com.example.inventory.stock.adapter.grpc;

import com.example.proto.stock.*;
import org.springframework.stereotype.Component;
import io.grpc.stub.StreamObserver;
import io.grpc.Status;
import java.util.NoSuchElementException;
import com.example.inventory.stock.application.CheckStockUseCase;

@Component
public class StockGrpcService extends StockServiceGrpc.StockServiceImplBase {
    private final CheckStockUseCase service;

    public StockGrpcService(CheckStockUseCase service) { this.service = service; }

    @Override
    public void checkStock(CheckStockRequest request, StreamObserver<CheckStockResponse> out) {
        try {
            var result = service.check(request.getProductId(), request.getQuantity());
            out.onNext(CheckStockResponse.newBuilder().setProductId(result.productId())
                    .setAvailableQuantity(result.availableQuantity()).setAvailable(result.available()).build());
            out.onCompleted();
        } catch (NoSuchElementException ex) {
            out.onError(Status.NOT_FOUND.withDescription(ex.getMessage()).asRuntimeException());
        } catch (IllegalArgumentException ex) {
            out.onError(Status.INVALID_ARGUMENT.withDescription(ex.getMessage()).asRuntimeException());
        }
    }
}
