package com.example.inventory.catalog.application;

import com.example.inventory.common.domain.Product;
import java.util.List;

public interface CatalogRepository {
    List<Product> findAll();
}
