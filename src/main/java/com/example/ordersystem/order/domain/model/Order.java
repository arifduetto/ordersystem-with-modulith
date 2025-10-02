package com.example.ordersystem.order.domain.model;

import org.jmolecules.ddd.annotation.AggregateRoot;

import java.math.BigDecimal;
import java.util.List;

@AggregateRoot
public class Order {
    private final OrderId id;
    private final List<OrderLine> orderLines;

    public Order(OrderId id, List<OrderLine> orderLines) {
        if (orderLines == null || orderLines.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one line item");
        }
        this.id = id;
        this.orderLines = List.copyOf(orderLines); // defensive copy
    }

    public OrderId id() { return id; }
    public List<OrderLine> orderLines() { return orderLines; }

    public BigDecimal totalAmount() {
        return orderLines.stream()
                .map(OrderLine::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
