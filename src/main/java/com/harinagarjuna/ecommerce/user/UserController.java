package com.harinagarjuna.ecommerce.user;

import com.harinagarjuna.ecommerce.user.dtos.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    // 1. Create SuperAdmin - Only once, no auth required (REMOVE AFTER FIRST USE!)
    @PostMapping("/super-admin")
    public ResponseEntity<UserResponseDTO> createSuperAdmin(@Valid @RequestBody UserRequestDTO dto) {
        return ResponseEntity.ok(userService.createSuperAdmin(dto));
    }

    // 2. SuperAdmin creates Admin (requires SUPER_ADMIN JWT)
    @PostMapping("/admin")
    public ResponseEntity<UserResponseDTO> createAdmin(@Valid @RequestBody UserRequestDTO dto) {
        return ResponseEntity.ok(userService.createAdmin(dto));
    }

    // 3. Admin or SuperAdmin creates regular User (requires ADMIN or SUPER_ADMIN JWT)
    @PostMapping("/user")
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO dto) {
        return ResponseEntity.ok(userService.createUser(dto));
    }

    // Public login
    @PostMapping("/auth/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO dto) {
        return ResponseEntity.ok(userService.login(dto));
    }

    // View own or any profile (authenticated users can view any profile, or restrict to own if needed)
    @GetMapping("/profile/{userId}")
    public ResponseEntity<UserResponseDTO> getProfile(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getProfile(userId));
    }

    // === MISSING ENDPOINT ADDED BELOW ===

    // Update profile (authenticated user can update their own profile)
    // You can add logic to extract userId from JWT if you want to restrict to self only
    @PutMapping("/profile/{userId}")
    public ResponseEntity<UserResponseDTO> updateProfile(
            @PathVariable Long userId,
            @Valid @RequestBody UserRequestDTO dto) {
        UserResponseDTO updated = userService.updateProfile(userId, dto);
        return ResponseEntity.ok(updated);
    }
}