package com.tech.JobPortal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tech.JobPortal.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
     // Find user by username
    User findByUsername(String username);

    // Find user by email
    User findByEmail(String email);

    // Optional: Spring Data allows this to check existence
    boolean existsByEmail(String email);

    
}
