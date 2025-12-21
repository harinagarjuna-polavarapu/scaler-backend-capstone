package com.harinagarjuna.ecommerce.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    // For superadmin check
    @Query("SELECT COUNT(u) > 0 FROM User u WHERE u.role = :role")
    boolean existsByRole(User.Role role);

    // For count check
    @Query("SELECT COUNT(u) FROM User u WHERE u.role = :role")
    long countByRole(User.Role role);
}