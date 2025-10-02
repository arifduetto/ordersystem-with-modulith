package com.example.ordersystem.order.domain.spi;

import com.example.ordersystem.order.domain.model.Order;
import com.example.ordersystem.order.domain.model.OrderId;
import org.jmolecules.ddd.annotation.Repository;

import java.util.Optional;

@Repository
public interface OrderRepository {
    Optional<Order> findById(OrderId orderId);
    void save(Order order);
}
