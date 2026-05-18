package org.example.bt2.controller;

import org.example.bt2.model.Order;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @PostMapping
    public Order createOrder(@RequestBody Order orderRequest) {

        String orderId = UUID.randomUUID().toString();

        Order newOrder = new Order(
                orderId,
                orderRequest.getCustomerName(),
                orderRequest.getAddress(),
                orderRequest.getProductId(),
                orderRequest.getQuantity()
        );

        return newOrder;
    }
}