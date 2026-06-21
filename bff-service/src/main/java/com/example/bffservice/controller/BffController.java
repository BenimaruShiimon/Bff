package com.example.bffservice.controller;

import com.example.bffservice.client.OrderServiceClient;
import com.example.bffservice.client.UserServiceClient;
import com.example.bffservice.model.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BffController {

    private final UserServiceClient userServiceClient;
    private final OrderServiceClient orderServiceClient;

    public BffController(UserServiceClient userServiceClient,
                         OrderServiceClient orderServiceClient) {
        this.userServiceClient = userServiceClient;
        this.orderServiceClient = orderServiceClient;
    }

    @GetMapping("/api/site-bff/user/{userId}")
    public ResponseEntity<UsersAndOrder> getUserProfileWithOrders(@PathVariable Long userId) {
        UserDto user = userServiceClient.getUser(userId);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        List<OrderDto> orders = orderServiceClient.getOrderByUser(userId);

        UsersAndOrder result = new UsersAndOrder(user, orders);
        return ResponseEntity.ok(result);
    }
}