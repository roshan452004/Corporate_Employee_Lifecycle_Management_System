package com.example.EmployeeLifecyclemanagementSystem.service;

import com.example.EmployeeLifecyclemanagementSystem.entities.User; // Must import your entity
import com.example.EmployeeLifecyclemanagementSystem.repositories.UserRepository; // Correct package
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Fetch user from DB
        User user = repository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // Build Spring Security UserDetails
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole()) // ADMIN / USER → Spring adds ROLE_ automatically
                .build();
    }
}

