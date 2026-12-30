package com.example.order.order.application;

import org.junit.jupiter.api.Test;
import java.util.*;
import com.example.order.common.Protocol;
import com.example.order.order.domain.*;
import static org.junit.jupiter.api.Assertions.*;

class CreateOrderUseCaseTest {
    record Fake(Protocol protocol, boolean available) implements StockGateway {
        public Reply check(String id, int quantity) {
            assertEquals("p1", id);
            assertEquals(2, quantity);
            return new Reply(available, 8);
        }
    }

    private final List<Order> saved = new ArrayList<>();
    private final CreateOrderUseCase service = new CreateOrderService(
            List.of(new Fake(Protocol.REST, true), new Fake(Protocol.GRPC, false)),
            order -> {
                saved.add(order);
                return order;
            });

    @Test
    void routesAndSavesBothOutcomes() {
        var confirmed = service.create("p1", 2, Protocol.REST);
        var rejected = service.create("p1", 2, Protocol.GRPC);
        assertEquals(OrderStatus.CONFIRMED, confirmed.status());
        assertEquals(OrderStatus.REJECTED, rejected.status());
        assertEquals(List.of(confirmed, rejected), saved);
    }

    @Test
    void invalidOrderIsNeverSaved() {
        assertThrows(IllegalArgumentException.class, () -> service.create("p1", 0, Protocol.GRPC));
        assertTrue(saved.isEmpty());
    }
}
