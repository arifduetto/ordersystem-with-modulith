package com.example.ordersystem.order.domain.model;

import org.jmolecules.ddd.annotation.Entity;

import java.math.BigDecimal;

@Entity
public class OrderLine {
    private final ProductId productId;
    private final int quantity;
    private final BigDecimal unitPrice;

    public OrderLine(ProductId productId, int quantity, BigDecimal unitPrice) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be > 0");
        if (unitPrice.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Price must be > 0");
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public ProductId productId() { return productId; }
    public int quantity() { return quantity; }
    public BigDecimal unitPrice() { return unitPrice; }

    public BigDecimal lineTotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
