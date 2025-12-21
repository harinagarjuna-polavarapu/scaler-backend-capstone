package com.harinagarjuna.ecommerce.user;

import com.harinagarjuna.ecommerce.user.dtos.*;

import java.util.List;

public interface UserService {

    /**
     * Create the first SuperAdmin (one-time only, no authentication required)
     */
    UserResponseDTO createSuperAdmin(UserRequestDTO dto);

    /**
     * Create a new Admin (only callable by SuperAdmin)
     */
    UserResponseDTO createAdmin(UserRequestDTO dto);

    /**
     * Create a regular User (callable by Admin or SuperAdmin)
     */
    UserResponseDTO createUser(UserRequestDTO dto);

    /**
     * Authenticate user and return JWT token
     */
    LoginResponseDTO login(LoginRequestDTO dto);

    /**
     * Get user profile by ID
     */
    UserResponseDTO getProfile(Long userId);

    /**
     * Update user profile (name, phone, address, optionally email)
     */
    UserResponseDTO updateProfile(Long userId, UserRequestDTO dto);
}