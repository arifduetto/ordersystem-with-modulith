package com.example.ordersystem.order.infrastructure.persistence;

import com.example.ordersystem.order.domain.model.Order;
import com.example.ordersystem.order.domain.model.OrderId;
import com.example.ordersystem.order.domain.model.OrderLine;
import com.example.ordersystem.order.domain.model.ProductId;
import com.example.ordersystem.order.domain.spi.OrderRepository;
import com.example.ordersystem.order.infrastructure.persistence.jpa.OrderJpaEntity;
import com.example.ordersystem.order.infrastructure.persistence.jpa.OrderLineJpaEntity;
import com.example.ordersystem.order.infrastructure.persistence.jpa.SpringDataOrderRepository;
import org.jmolecules.ddd.annotation.Repository;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Repository
@Component
public class JpaOrderRepositoryAdapter implements OrderRepository {

    private final SpringDataOrderRepository jpaRepo;

    public JpaOrderRepositoryAdapter(SpringDataOrderRepository jpaRepo) {
        this.jpaRepo = jpaRepo;
    }

    @Override
    public Optional<Order> findById(OrderId orderId) {
        return jpaRepo.findById(orderId.value()).map(this::toDomain);
    }

    @Override
    public void save(Order order) {
        jpaRepo.save(toJpa(order));
    }

    private Order toDomain(OrderJpaEntity jpa) {
        var lines = jpa.getLines().stream()
                .map(orderLineJpa -> new OrderLine(
                        new ProductId(orderLineJpa.getProductId()),
                        orderLineJpa.getQuantity(),
                        orderLineJpa.getUnitPrice()
                ))
                .toList();
        return new Order(new OrderId(jpa.getId()), lines);
    }

    private OrderJpaEntity toJpa(Order order) {
        UUID id = order.id().value();
        var jpa = new OrderJpaEntity(id);
        order.orderLines().forEach(l -> {
            var lineJpa = new OrderLineJpaEntity(
                    l.productId().value(),
                    l.quantity(),
                    l.unitPrice()
            );
            jpa.addLine(lineJpa);
        });
        return jpa;
    }
}
