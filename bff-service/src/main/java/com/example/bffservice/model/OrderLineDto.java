package com.example.bffservice.model;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class OrderLineDto {
    private Long id;
    private String productName;
    private Integer productCount;
    private Double price;
}
