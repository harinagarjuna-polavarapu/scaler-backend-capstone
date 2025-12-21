package com.harinagarjuna.ecommerce.user.dtos;

import com.harinagarjuna.ecommerce.user.User;
import lombok.Data;

@Data
public class UserResponseDTO {

    private Long id;

    private String email;

    private String username;

    private String phone;

    private String address;

    private User.Role role;
}