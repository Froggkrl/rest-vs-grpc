package com.example.inventory.common.persistence;

import java.util.*;
import com.example.inventory.common.domain.Product;
import com.example.inventory.stock.application.StockRepository;
import com.example.inventory.catalog.application.CatalogRepository;
import org.springframework.stereotype.Component;

/** Оба порта читают один неизменяемый снимок склада. */
@Component
public class InMemoryProductStore implements StockRepository, CatalogRepository {
    private final List<Product> products = List.of(
            new Product("p1", "Keyboard", 10),
            new Product("p2", "Mouse", 3),
            new Product("p3", "Monitor", 0),
            new Product("p4", "Headphones", 7));

    public List<Product> findAll() { return products; }

    public Optional<Product> findById(String id) {
        return products.stream().filter(p -> p.id().equals(id)).findFirst();
    }
}
