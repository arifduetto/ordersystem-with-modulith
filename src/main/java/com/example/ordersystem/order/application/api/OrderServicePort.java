package com.example.ordersystem.order.application.api;

import com.example.ordersystem.order.domain.model.Order;
import com.example.ordersystem.order.domain.model.OrderId;

import java.util.Optional;

public interface OrderServicePort {
    OrderId placeOrder(PlaceOrderCommand command);
    Optional<Order> findById(OrderId orderId);
}
