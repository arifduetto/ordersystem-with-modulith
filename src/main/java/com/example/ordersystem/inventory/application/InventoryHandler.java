package com.example.ordersystem.inventory.application;

import com.example.ordersystem.inventory.domain.event.InventoryReservedEvent;
import com.example.ordersystem.order.domain.event.OrderPlacedEvent;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryHandler {

    private final ApplicationEventPublisher publisher;

    InventoryHandler(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    @ApplicationModuleListener
    void on(OrderPlacedEvent event) {
        System.out.println("Inventory reserved for order: " + event.orderId());

        // publish result
        publisher.publishEvent(new InventoryReservedEvent(event.orderId()));
    }
}
