package com.example.ordersystem.order.infrastructure.rest;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record CreateOrderRequest(List<Line> items) {
    public record Line(UUID productId, int quantity, BigDecimal unitPrice) {}
}
