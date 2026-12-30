package com.example.order.catalog.adapter.web;

import com.example.order.catalog.application.GetCatalogUseCase;
import com.example.order.catalog.domain.CatalogItem;
import com.example.order.common.Protocol;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
public record CatalogController(GetCatalogUseCase service) {
    @GetMapping("/catalog")
    public List<CatalogItem> catalog(@RequestParam String protocol) {
        return service.get(Protocol.parse(protocol));
    }
}
