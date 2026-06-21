package com.example.orderservice.model;

import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class Order {
    private Long id;
    private Long userId;
    private Double amount;
    private String currency;
    private List<OrderLine> orderLines;
}
