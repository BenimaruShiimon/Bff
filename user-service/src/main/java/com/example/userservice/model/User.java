package com.example.userservice.model;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class User {
    private long id;
    private String fullName;
    private String address;
    private String phoneNumber;
    private String email;
}
