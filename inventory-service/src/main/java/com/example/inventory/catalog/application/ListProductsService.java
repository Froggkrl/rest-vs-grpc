package com.example.inventory.catalog.application;

import com.example.inventory.common.domain.Product;
import java.util.List;

public record ListProductsService(CatalogRepository repository) implements ListProductsUseCase {
    public List<Product> list() { return repository.findAll(); }
}
