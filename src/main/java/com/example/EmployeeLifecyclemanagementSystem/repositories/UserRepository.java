package com.example.EmployeeLifecyclemanagementSystem.repositories;

import com.example.EmployeeLifecyclemanagementSystem.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
