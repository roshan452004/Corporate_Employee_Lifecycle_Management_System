package com.example.EmployeeLifecyclemanagementSystem.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LeaveRequest {
    @NotNull
    private Long employeeId;

    @NotNull
    private String startDate; // format: YYYY-MM-DD

    @NotNull
    private String endDate; // format: YYYY-MM-DD

    @NotNull
    private String reason;
}

