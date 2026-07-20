package com.intelliflow.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class EmployeeDTO {


    @NotBlank(message = "First Name is required")
    private String firstName;


    private String lastName;


    @Email(message = "Invalid Email")
    private String email;


    private String phone;


    private String designation;


    private Double salary;


    private LocalDate joiningDate;


    private String status;


    private Long departmentId;

}