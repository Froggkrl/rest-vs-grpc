package com.example.order.catalog.application;

import com.example.order.catalog.domain.CatalogItem;
import com.example.order.common.Protocol;
import java.util.List;

public interface CatalogGateway {
    Protocol protocol();
    List<CatalogItem> fetchAll();
}
