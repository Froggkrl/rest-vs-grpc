package com.example.order.common.config;

import org.springframework.context.annotation.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestClient;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.List;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import com.example.order.order.application.*;
import com.example.order.catalog.application.*;
import com.example.order.benchmark.application.*;

@Configuration
public class InventoryClientConfig {
    @Bean
    RestClient inventoryClient(@Value("${inventory.rest-url}") String url) {
        var http = HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1)
                .connectTimeout(Duration.ofSeconds(2)).build();
        var factory = new JdkClientHttpRequestFactory(http);
        factory.setReadTimeout(Duration.ofSeconds(3));
        return RestClient.builder().baseUrl(url).requestFactory(factory).build();
    }

    @Bean(destroyMethod = "shutdownNow")
    ManagedChannel inventoryChannel(@Value("${inventory.grpc-address}") String address) {
        return ManagedChannelBuilder.forTarget(address).usePlaintext().build();
    }

    @Bean
    CreateOrderUseCase orders(List<StockGateway> gateways, OrderRepository repository) {
        return new CreateOrderService(gateways, repository);
    }

    @Bean
    GetCatalogUseCase catalog(List<CatalogGateway> gateways) {
        return new GetCatalogService(gateways);
    }

    @Bean
    RunBenchmarkUseCase benchmark(List<StockGateway> gateways) {
        return new RunBenchmarkService(gateways);
    }
}
