package com.harinagarjuna.ecommerce.user;

import com.harinagarjuna.ecommerce.common.exception.ResourceNotFoundException;
import com.harinagarjuna.ecommerce.configs.JwtUtil;
import com.harinagarjuna.ecommerce.user.dtos.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    /**
     * 1. CREATE SUPER_ADMIN (ONE-TIME, NO AUTH REQUIRED)
     * Only works if no superadmin exists
     */
    public UserResponseDTO createSuperAdmin(UserRequestDTO dto) {
        if (userRepository.existsByRole(User.Role.SUPER_ADMIN)) {
            throw new RuntimeException("SuperAdmin already exists. Use admin endpoints instead.");
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User superAdmin = new User();
        superAdmin.setEmail(dto.getEmail());
        superAdmin.setPassword(passwordEncoder.encode(dto.getPassword()));
        superAdmin.setUsername(dto.getUsername() != null ? dto.getUsername() : "Super Admin");
        superAdmin.setPhone(dto.getPhone());
        superAdmin.setAddress(dto.getAddress());
        superAdmin.setRole(User.Role.SUPER_ADMIN);

        User saved = userRepository.save(superAdmin);
        return mapToResponseDTO(saved);
    }

    /**
     * 2. CREATE ADMIN (SUPER_ADMIN ONLY)
     */
    public UserResponseDTO createAdmin(UserRequestDTO dto) {
        // Only callable by SUPER_ADMIN (checked in controller/security)
        if (!isSuperAdminExists()) {
            throw new RuntimeException("SuperAdmin must exist first");
        }
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username already registered");
        }

        User admin = new User();
        admin.setEmail(dto.getEmail());
        admin.setPassword(passwordEncoder.encode(dto.getPassword()));
        admin.setUsername(dto.getUsername() != null ? dto.getUsername() : "Admin");
        admin.setPhone(dto.getPhone());
        admin.setAddress(dto.getAddress());
        admin.setRole(User.Role.ADMIN);

        User saved = userRepository.save(admin);
        return mapToResponseDTO(saved);
    }

    /**
     * 3. CREATE USER (SUPER_ADMIN or ADMIN only)
     */
    public UserResponseDTO createUser(UserRequestDTO dto) {
        // Callable by SUPER_ADMIN or ADMIN (checked in controller/security)
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("User name already registered");
        }

        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setUsername(dto.getUsername());
        user.setPhone(dto.getPhone());
        user.setAddress(dto.getAddress());
        user.setRole(User.Role.USER);

        User saved = userRepository.save(user);
        return mapToResponseDTO(saved);
    }

    /**
     * Login - works for all roles
     */
    public LoginResponseDTO login(LoginRequestDTO dto) {
        User user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getId(), user.getRole().name());

        LoginResponseDTO response = new LoginResponseDTO();
        response.setUserId(user.getId());
        response.setEmail(user.getEmail());
        response.setUsername(user.getUsername());
        response.setRole(user.getRole().name());
        response.setToken(token);
        return response;
    }

    /**
     * Get user profile
     */
    public UserResponseDTO getProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));
        return mapToResponseDTO(user);
    }

    /**
     * Update profile (name, phone, address only)
     */
    public UserResponseDTO updateProfile(Long userId, UserRequestDTO dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));

        if (dto.getEmail() != null && !dto.getEmail().equals(user.getEmail())) {
            if (userRepository.existsByEmail(dto.getEmail())) {
                throw new RuntimeException("Email already in use");
            }
            user.setEmail(dto.getEmail());
        }

        user.setUsername(dto.getUsername());
        user.setPhone(dto.getPhone());
        user.setAddress(dto.getAddress());

        User updated = userRepository.save(user);
        return mapToResponseDTO(updated);
    }

    /**
     * Admin/SuperAdmin: List all users
     */
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .filter(u -> !u.getIsDeleted())
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    /**
     * Admin/SuperAdmin: Soft delete user
     */
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));
        user.setIsDeleted(true);
        userRepository.save(user);
    }

    // Helper: Check if superadmin exists
    private boolean isSuperAdminExists() {
        return userRepository.countByRole(User.Role.SUPER_ADMIN) > 0;
    }

    // Helper: Map entity to DTO
    private UserResponseDTO mapToResponseDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setUsername(user.getUsername());
        dto.setPhone(user.getPhone());
        dto.setAddress(user.getAddress());
        dto.setRole(user.getRole());
        return dto;
    }
}