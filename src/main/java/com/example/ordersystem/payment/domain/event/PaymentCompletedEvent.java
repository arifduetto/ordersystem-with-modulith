package com.example.ordersystem.payment.domain.event;

import java.util.UUID;

public record PaymentCompletedEvent(UUID orderId) {
}
