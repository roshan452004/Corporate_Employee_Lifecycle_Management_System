package com.example.EmployeeLifecyclemanagementSystem.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AttendanceRequest {
    @NotNull
    private Long employeeId;

    @NotNull
    private String date; // format: YYYY-MM-DD
}

