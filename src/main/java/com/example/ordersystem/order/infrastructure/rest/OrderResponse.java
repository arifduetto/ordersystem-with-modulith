package com.example.ordersystem.order.infrastructure.rest;

import com.example.ordersystem.order.domain.model.Order;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record OrderResponse(UUID id, List<Line> items, BigDecimal total) {

    public static OrderResponse from(Order order) {
        var items = order.orderLines().stream()
                .map(l -> new Line(l.productId().value(), l.quantity(), l.unitPrice()))
                .toList();

        return new OrderResponse(order.id().value(), items, order.totalAmount());
    }

    public record Line(UUID productId, int quantity, BigDecimal unitPrice) {}
}
