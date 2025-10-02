package com.example.ordersystem.order.infrastructure.rest;

import com.example.ordersystem.order.application.api.CreateOrderLine;
import com.example.ordersystem.order.application.api.OrderServicePort;
import com.example.ordersystem.order.application.api.PlaceOrderCommand;
import com.example.ordersystem.order.domain.model.OrderId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderServicePort orderService;

    public OrderController(OrderServicePort orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<CreateOrderResponse> create(@RequestBody CreateOrderRequest request) {
        var lines = request.items().stream()
                .map(l -> new CreateOrderLine(l.productId(), l.quantity(), l.unitPrice()))
                .collect(Collectors.toList());

        OrderId id = orderService.placeOrder(PlaceOrderCommand.of(lines));
        return ResponseEntity.ok(new CreateOrderResponse(id.value()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getById(@PathVariable UUID id) {
        return orderService.findById(new OrderId(id))
                .map(order -> ResponseEntity.ok(OrderResponse.from(order)))
                .orElse(ResponseEntity.notFound().build());
    }
}
