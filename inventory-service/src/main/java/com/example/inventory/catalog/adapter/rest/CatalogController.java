package com.example.inventory.catalog.adapter.rest;

import org.springframework.web.bind.annotation.*;
import com.example.inventory.catalog.application.ListProductsUseCase;
import java.util.List;

@RestController
public record CatalogController(ListProductsUseCase service) {
    @GetMapping("/products")
    public List<ProductResponse> products() {
        return service.list().stream()
                .map(p -> new ProductResponse(p.id(), p.name(), p.quantity())).toList();
    }
}
