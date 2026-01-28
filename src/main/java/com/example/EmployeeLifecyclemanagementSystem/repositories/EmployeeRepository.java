package com.example.EmployeeLifecyclemanagementSystem.repositories;

import com.example.EmployeeLifecyclemanagementSystem.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
