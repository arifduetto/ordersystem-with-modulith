package com.example.ordersystem.notification.application;

import com.example.ordersystem.shipping.domain.event.ShipmentCreatedEvent;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
class NotificationHandler {
    @ApplicationModuleListener
    void on(ShipmentCreatedEvent event) {
        System.out.println("Notification sent for shipment: " + event.orderId());
    }
}
