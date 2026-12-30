package com.example.inventory.stock.application;

import org.junit.jupiter.api.Test;
import java.util.*;
import com.example.inventory.common.domain.Product;
import static org.junit.jupiter.api.Assertions.*;

class CheckStockUseCaseTest {
    private final CheckStockUseCase stock = new CheckStockService(id ->
            Optional.of(new Product("p1", "Keyboard", 3)).filter(p -> p.id().equals(id)));

    @Test
    void exactAndInsufficientStock() {
        assertTrue(stock.check("p1", 3).available());
        assertFalse(stock.check("p1", 4).available());
        assertEquals(3, stock.check("p1", 1).availableQuantity());
    }

    @Test
    void missingProduct() {
        assertThrows(NoSuchElementException.class, () -> stock.check("unknown", 1));
    }

    @Test
    void invalidQuantity() {
        for (int n : List.of(0, -1))
            assertThrows(IllegalArgumentException.class, () -> stock.check("p1", n));
    }
}
