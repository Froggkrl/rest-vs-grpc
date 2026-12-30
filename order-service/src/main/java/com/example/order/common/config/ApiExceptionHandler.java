package com.example.order.common.config;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.*;
import io.grpc.StatusRuntimeException;
import java.util.Map;
import java.net.http.HttpTimeoutException;

/** Сохраняет одинаковую семантику ошибок для обоих клиентов склада. */
@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(IllegalArgumentException.class)
    ResponseEntity<?> invalid(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(StatusRuntimeException.class)
    ResponseEntity<?> grpc(StatusRuntimeException ex) {
        return upstream(switch (ex.getStatus().getCode()) {
            case NOT_FOUND -> 404;
            case INVALID_ARGUMENT -> 400;
            case DEADLINE_EXCEEDED -> 504;
            case UNAVAILABLE -> 503;
            default -> 502;
        });
    }

    @ExceptionHandler(RestClientException.class)
    ResponseEntity<?> rest(RestClientException ex) {
        if (ex instanceof RestClientResponseException response)
            return upstream(response.getStatusCode().value());
        if (ex instanceof ResourceAccessException)
            return upstream(ex.getCause() instanceof HttpTimeoutException ? 504 : 503);
        return upstream(502);
    }

    private ResponseEntity<?> upstream(int code) {
        String message = switch (code) {
            case 400 -> "Invalid stock request";
            case 404 -> "Product not found";
            case 503 -> "Inventory unavailable";
            case 504 -> "Inventory timeout";
            default -> "Inventory error";
        };
        return ResponseEntity.status(switch (code) {
            case 400, 404, 503, 504 -> code;
            default -> 502;
        }).body(Map.of("error", message));
    }
}
