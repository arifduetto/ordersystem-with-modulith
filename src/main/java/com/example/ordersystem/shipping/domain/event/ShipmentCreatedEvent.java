package com.example.ordersystem.shipping.domain.event;

import java.util.UUID;

public record ShipmentCreatedEvent(UUID orderId) {
}
