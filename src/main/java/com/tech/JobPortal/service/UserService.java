package com.tech.JobPortal.service;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.tech.JobPortal.entity.User;
public interface UserService extends UserDetailsService {
    User saveUser(User user);
    User findByUsername(String username);
    List<User> getAllUsers();
        boolean existsByEmail(String email);     // ✅ add this
    User findByEmailAndPassword(String email, String password);
      User findByEmail(String email);
}
