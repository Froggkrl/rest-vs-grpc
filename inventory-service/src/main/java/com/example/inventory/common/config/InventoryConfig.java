package com.example.inventory.common.config;

import org.springframework.context.annotation.*;
import org.springframework.beans.factory.annotation.Value;
import io.grpc.*;
import com.example.inventory.stock.application.*;
import com.example.inventory.catalog.application.*;
import java.util.List;

@Configuration
public class InventoryConfig {
    @Bean
    CheckStockUseCase stock(StockRepository repository) {
        return new CheckStockService(repository);
    }

    @Bean
    ListProductsUseCase catalog(CatalogRepository repository) {
        return new ListProductsService(repository);
    }

    @Bean(initMethod = "start", destroyMethod = "shutdown")
    Server grpcServer(@Value("${grpc.port}") int port, List<BindableService> services) {
        var builder = ServerBuilder.forPort(port);
        services.forEach(builder::addService);
        return builder.build();
    }
}
