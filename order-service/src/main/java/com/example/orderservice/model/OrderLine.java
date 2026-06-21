package com.example.orderservice.model;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class OrderLine {
    private Long id;
    private String productName;
    private Integer productCount;
    private Double price;
}
