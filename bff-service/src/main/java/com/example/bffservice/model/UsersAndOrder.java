package com.example.bffservice.model;

import lombok.*;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@EqualsAndHashCode
public class UsersAndOrder {
    private UserDto users;
    private List<OrderDto> orders;
}
