package com.harinagarjuna.ecommerce.user.dtos;

import lombok.Data;

@Data
public class LoginResponseDTO {

    private Long userId;

    private String email;

    private String username;

    private String role;

    private String token;
}