package com.tech.JobPortal.service;

import java.util.List;

import com.tech.JobPortal.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;
public interface UserService extends UserDetailsService {
    User saveUser(User user);
    User findByUsername(String username);
    List<User> getAllUsers();
        boolean existsByEmail(String email);     // ✅ add this
    User findByEmailAndPassword(String email, String password);

}
