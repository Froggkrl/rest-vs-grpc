package com.example.inventory.stock.adapter.rest;

import org.springframework.web.bind.annotation.*;
import com.example.inventory.stock.application.CheckStockUseCase;
import java.util.*;
import org.springframework.http.HttpStatus;

@RestController
public record StockController(CheckStockUseCase service) {
    @GetMapping("/stock/{productId}")
    public StockResponse check(@PathVariable String productId, @RequestParam int quantity) {
        var result = service.check(productId, quantity);
        return new StockResponse(result.productId(), result.availableQuantity(), result.available());
    }

    @ExceptionHandler(NoSuchElementException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    Map<String, String> missing(NoSuchElementException ex) { return Map.of("error", ex.getMessage()); }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Map<String, String> invalid(IllegalArgumentException ex) { return Map.of("error", ex.getMessage()); }
}
