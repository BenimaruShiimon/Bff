package com.example.bffservice.client;

import com.example.bffservice.model.OrderDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class OrderServiceClient {
    private final RestClient restClient;
    private final String orderServiceEndpoint;

    public OrderServiceClient(@Value("${order-service.url}") String orderServiceEndpoint) {
        this.orderServiceEndpoint = orderServiceEndpoint;
        this.restClient = RestClient.create();
    }

    public List<OrderDto> getOrderByUser(Long userId) {
        try {
            return restClient.get()
                    .uri(orderServiceEndpoint + "/api/orders/by-user/{user}", userId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<OrderDto>>() {
                    });
        } catch (Exception e) {
            return List.of();
        }
    }
}