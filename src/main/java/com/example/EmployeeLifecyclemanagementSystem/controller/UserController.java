package com.example.EmployeeLifecyclemanagementSystem.controller;

import com.example.EmployeeLifecyclemanagementSystem.dto.AttendanceRequest;
import com.example.EmployeeLifecyclemanagementSystem.dto.LeaveRequest;
import com.example.EmployeeLifecyclemanagementSystem.repositories.EmployeeRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@Tag(name = "USER OPERATIONS", description = "Accessible by normal users")
public class UserController {

    @Autowired
    private EmployeeRepository employeeRepository;

    // -------------------- POST: Mark Attendance --------------------
    @PostMapping("/mark-attendance")
    public ResponseEntity<String> markAttendance(@Valid @RequestBody AttendanceRequest request) {
        // In a real app, you would save attendance in DB, here just return success message
        return new ResponseEntity<>(
                "Attendance marked for Employee ID: " + request.getEmployeeId() + " on " + request.getDate(),
                HttpStatus.OK
        );
    }

    // -------------------- POST: Request Leave --------------------
    @PostMapping("/request-leave")
    public ResponseEntity<String> requestLeave(@Valid @RequestBody LeaveRequest request) {
        // In a real app, you would save leave request in DB, here just return success message
        return new ResponseEntity<>(
                "Leave requested for Employee ID: " + request.getEmployeeId() + " from " + request.getStartDate() +
                        " to " + request.getEndDate() + " Reason: " + request.getReason(),
                HttpStatus.OK
        );
    }
}
