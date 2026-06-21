package com.example.orderservice.controller;

import com.example.orderservice.model.Order;
import com.example.orderservice.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/api/orders/by-user/{user}")
    public ResponseEntity<List<Order>> getOrderByUser(@PathVariable Long user) {
        List<Order> orderList = orderService.getOrderByUserId(user);
        return ResponseEntity.ok(orderList);
    }
}
