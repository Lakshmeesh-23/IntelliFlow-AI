package com.intelliflow.attendance.entity;

import com.intelliflow.employee.entity.Employee;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "attendance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Attendance {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private LocalDate attendanceDate;


    private String status;


    private String checkInTime;


    private String checkOutTime;


    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

}