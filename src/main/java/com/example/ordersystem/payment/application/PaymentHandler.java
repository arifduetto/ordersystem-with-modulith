package com.example.ordersystem.payment.application;

import com.example.ordersystem.inventory.domain.event.InventoryReservedEvent;
import com.example.ordersystem.payment.domain.event.PaymentCompletedEvent;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentHandler {
    private final ApplicationEventPublisher publisher;

    PaymentHandler(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    @ApplicationModuleListener
    void on(InventoryReservedEvent event) {
        System.out.println("Payment processed for order: " + event.orderId());

        // publish result
        publisher.publishEvent(new PaymentCompletedEvent(event.orderId()));
    }
}
