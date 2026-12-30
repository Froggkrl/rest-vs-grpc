package com.example.order.benchmark.application;

import com.example.order.benchmark.domain.BenchmarkResult;
import com.example.order.common.Protocol;

public interface RunBenchmarkUseCase {
    BenchmarkResult run(Protocol protocol, int requests);
}
