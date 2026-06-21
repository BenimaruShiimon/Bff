package com.example.bffservice.model;

import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class OrderDto {
    private Long id;
    private Long userId;
    private Double amount;
    private String currency;
    private List<OrderLineDto> orderLines;
}
