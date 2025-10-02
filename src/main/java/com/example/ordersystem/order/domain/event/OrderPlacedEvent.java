package com.example.ordersystem.order.domain.event;

import java.util.UUID;

public record OrderPlacedEvent(UUID orderId) {
}
