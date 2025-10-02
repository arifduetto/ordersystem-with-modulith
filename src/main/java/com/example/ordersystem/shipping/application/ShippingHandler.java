package com.example.ordersystem.shipping.application;

import com.example.ordersystem.inventory.domain.event.InventoryReservedEvent;
import com.example.ordersystem.payment.domain.event.PaymentCompletedEvent;
import com.example.ordersystem.shipping.domain.event.ShipmentCreatedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
public class ShippingHandler {
    private final ApplicationEventPublisher publisher;

    ShippingHandler(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    @ApplicationModuleListener
    void on(PaymentCompletedEvent event) {
        System.out.println("Shipment created for order: " + event.orderId());

        // publish result
        publisher.publishEvent(new ShipmentCreatedEvent(event.orderId()));
    }
}
