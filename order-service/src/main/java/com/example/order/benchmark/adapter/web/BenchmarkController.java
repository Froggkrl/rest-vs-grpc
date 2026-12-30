package com.example.order.benchmark.adapter.web;

import com.example.order.common.Protocol;
import com.example.order.benchmark.application.RunBenchmarkUseCase;
import com.example.order.benchmark.domain.BenchmarkResult;
import org.springframework.web.bind.annotation.*;

@RestController
public record BenchmarkController(RunBenchmarkUseCase service) {
    @GetMapping("/benchmark")
    public BenchmarkResult run(@RequestParam String protocol, @RequestParam(defaultValue = "1000") int requests) {
        return service.run(Protocol.parse(protocol), requests);
    }
}
