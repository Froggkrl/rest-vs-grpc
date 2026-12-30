package com.example.order.common;


/** Протокол обращения к складу. */
public enum Protocol {
    REST, GRPC;

    public static Protocol parse(String value) {
        return switch (value.toLowerCase(java.util.Locale.ROOT)) {
            case "rest" -> REST;
            case "grpc" -> GRPC;
            default -> throw new IllegalArgumentException("Expected protocol=rest or grpc");
        };
    }
}
