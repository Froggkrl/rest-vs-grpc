package com.example.inventory.stock.application;

import com.example.inventory.common.domain.Product;
import java.util.Optional;

/** Выходной порт: доступ к остаткам. */
public interface StockRepository {
    Optional<Product> findById(String productId);
}
