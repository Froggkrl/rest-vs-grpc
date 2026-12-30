package com.example.order.order.adapter.grpc;

import com.example.order.order.application.StockGateway;
import com.example.order.common.Protocol;
import org.springframework.stereotype.Component;
import com.example.proto.stock.*;
import io.grpc.ManagedChannel;
import java.util.concurrent.TimeUnit;

@Component
public record GrpcStockGateway(ManagedChannel channel) implements StockGateway {
    public Protocol protocol() { return Protocol.GRPC; }

    public Reply check(String id, int quantity) {
        var request = CheckStockRequest.newBuilder().setProductId(id).setQuantity(quantity).build();
        var reply = StockServiceGrpc.newBlockingStub(channel)
                .withDeadlineAfter(3, TimeUnit.SECONDS).checkStock(request);
        return new Reply(reply.getAvailable(), reply.getSerializedSize());
    }
}
