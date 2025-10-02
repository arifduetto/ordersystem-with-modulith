package com.example.ordersystem.order.application.api;

import java.util.List;

public record PlaceOrderCommand(List<CreateOrderLine> lineItems) {

    public static PlaceOrderCommand of(List<CreateOrderLine> lineItems) {
        if (lineItems == null || lineItems.isEmpty()) {
            throw new IllegalArgumentException("lineItems must not be null or empty");
        }
        return new PlaceOrderCommand(lineItems);
    }
}
