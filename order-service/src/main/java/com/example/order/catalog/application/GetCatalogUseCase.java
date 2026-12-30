package com.example.order.catalog.application;

import com.example.order.catalog.domain.CatalogItem;
import com.example.order.common.Protocol;
import java.util.List;

public interface GetCatalogUseCase {
    List<CatalogItem> get(Protocol protocol);
}
