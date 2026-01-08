package com.gaurang.orderservice.controller;

import com.gaurang.orderservice.dto.CreateOrderRequest;
import com.gaurang.orderservice.dto.OrderResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @PostMapping
    public OrderResponse createOrder(@Valid @RequestBody CreateOrderRequest request) {
        // Generate orderId (later we will save in DB + send Kafka event)
        String orderId = UUID.randomUUID().toString();
        return new OrderResponse(orderId, "ORDER_CREATED");
    }
}
