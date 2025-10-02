package com.example.ordersystem.order.domain.model;

import org.jmolecules.ddd.annotation.ValueObject;

import java.util.UUID;

@ValueObject
public record ProductId(UUID value) {}
