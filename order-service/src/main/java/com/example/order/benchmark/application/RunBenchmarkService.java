package com.example.order.benchmark.application;

import com.example.order.common.Protocol;
import com.example.order.order.application.StockGateway;
import com.example.order.benchmark.domain.BenchmarkResult;
import java.util.*;

public record RunBenchmarkService(List<StockGateway> gateways) implements RunBenchmarkUseCase {
    public BenchmarkResult run(Protocol protocol, int requests) {
        if (requests < 1 || requests > 10000)
            throw new IllegalArgumentException("requests must be between 1 and 10000");
        var gateway = gateways.stream().filter(g -> g.protocol() == protocol).findFirst().orElseThrow();
        for (int i = 0; i < 20; i++) gateway.check("p1", 1);

        long[] times = new long[requests];
        int bytes = 0;
        for (int i = 0; i < requests; i++) {
            long start = System.nanoTime();
            var reply = gateway.check("p1", 1);
            times[i] = System.nanoTime() - start;
            bytes = reply.payloadBytes();
        }
        Arrays.sort(times);
        double avg = Arrays.stream(times).average().orElseThrow() / 1e6;
        // Ближайший ранг, индексация массива начинается с нуля.
        double p95 = times[(int) Math.ceil(requests * 0.95) - 1] / 1e6;
        return new BenchmarkResult(protocol, requests, avg, p95, bytes);
    }
}
