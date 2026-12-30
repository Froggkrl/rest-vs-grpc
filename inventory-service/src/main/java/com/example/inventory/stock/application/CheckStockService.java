package com.example.inventory.stock.application;

import com.example.inventory.stock.domain.StockStatus;
import java.util.NoSuchElementException;

public record CheckStockService(StockRepository repository) implements CheckStockUseCase {
    public StockStatus check(String id, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be positive");
        var product = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found"));
        return new StockStatus(id, product.quantity(), product.quantity() >= quantity);
    }
}
