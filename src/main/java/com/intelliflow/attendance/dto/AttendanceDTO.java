package com.intelliflow.attendance.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AttendanceDTO {


    @NotNull(message = "Employee id required")
    private Long employeeId;


    private LocalDate attendanceDate;


    private String status;


    private String checkInTime;


    private String checkOutTime;

}