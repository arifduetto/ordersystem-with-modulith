package com.example.ordersystem.inventory.domain.event;

import java.util.UUID;

public record InventoryReservedEvent(UUID orderId) {
}
