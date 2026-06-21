package com.example.bffservice.model;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class UserDto {
    private Long id;
    private String fullName;
    private String address;
    private String phoneNumber;
    private String email;
}
