package com.example.ordersystem.order.application.service;

import com.example.ordersystem.order.application.api.CreateOrderLine;
import com.example.ordersystem.order.application.api.OrderServicePort;
import com.example.ordersystem.order.application.api.PlaceOrderCommand;
import com.example.ordersystem.order.domain.event.OrderPlacedEvent;
import com.example.ordersystem.order.domain.model.Order;
import com.example.ordersystem.order.domain.model.OrderId;
import com.example.ordersystem.order.domain.model.OrderLine;
import com.example.ordersystem.order.domain.model.ProductId;
import com.example.ordersystem.order.domain.spi.OrderRepository;
import org.jmolecules.ddd.annotation.Service;
import org.springframework.context.ApplicationEventPublisher;

import java.util.Optional;

@Service
public class OrderApplicationService implements OrderServicePort {

    private final OrderRepository orderRepository;
    private final ApplicationEventPublisher publisher;

    public OrderApplicationService(OrderRepository orderRepository, ApplicationEventPublisher publisher) {
        this.orderRepository = orderRepository;
        this.publisher = publisher;
    }

    @Override
    public OrderId placeOrder(PlaceOrderCommand command) {
        var lineItems = command.lineItems();
        if (lineItems == null || lineItems.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one line item");
        }

        // rule: no duplicate products
        var productIds = lineItems.stream().map(CreateOrderLine::productId).toList();
        var uniqueProductIds = new java.util.HashSet<>(productIds);
        if (uniqueProductIds.size() != productIds.size()) {
            throw new IllegalArgumentException("Order contains duplicate products");
        }

        var orderLines = lineItems.stream()
                .map(li -> new OrderLine(
                        new ProductId(li.productId()),
                        li.quantity(),
                        li.unitPrice()
                ))
                .toList();

        var order = new Order(OrderId.newId(), orderLines);

        orderRepository.save(order);

        // New: Publish event so other modules (Inventory, Payment, etc.) can react
        publisher.publishEvent(new OrderPlacedEvent(order.id().value()));

        return order.id();
    }

    @Override
    public Optional<Order> findById(OrderId orderId) {
        return orderRepository.findById(orderId);
    }
}
