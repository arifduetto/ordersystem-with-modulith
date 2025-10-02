package com.example.ordersystem.order.infrastructure.persistence.jpa;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "orders")
public class OrderJpaEntity {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.EAGER // OK for POC, but prefer LAZY in prod
    )
    private List<OrderLineJpaEntity> lines = new ArrayList<>();

    protected OrderJpaEntity() {} // JPA only

    public OrderJpaEntity(UUID id) {
        this.id = id;
    }

    public UUID getId() { return id; }
    public List<OrderLineJpaEntity> getLines() { return lines; }

    public void addLine(OrderLineJpaEntity line) {
        line.setOrder(this);
        lines.add(line);
    }
}
