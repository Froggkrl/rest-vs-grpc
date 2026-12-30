package com.example.order.benchmark.domain;

import com.example.order.common.Protocol;

/** Итоги замера; время в миллисекундах. */
public record BenchmarkResult(Protocol protocol, int requests, double avgMs, double p95Ms, int payloadBytes) {}
