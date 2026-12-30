package com.example.inventory.stock.application;

import com.example.inventory.stock.domain.StockStatus;

/** Входной порт: общий для REST и gRPC. */
public interface CheckStockUseCase {
    StockStatus check(String productId, int requestedQuantity);
}
