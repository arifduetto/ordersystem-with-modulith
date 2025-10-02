package com.example.ordersystem.order.infrastructure.configuration;

import com.example.ordersystem.order.application.api.OrderServicePort;
import com.example.ordersystem.order.application.service.OrderApplicationService;
import com.example.ordersystem.order.domain.spi.OrderRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public OrderServicePort orderServicePort(OrderRepository orderRepository, ApplicationEventPublisher publisher) {
        // Pure application service, no Spring annotations
        return new OrderApplicationService(orderRepository, publisher);
    }
}
