package com.intelliflow.department.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "deparments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deptId;

    @Column(nullable = false)
    private String deptName;
    @Column(unique = true , nullable = false)
    private String deptCode;
    private String deptDescription;
}
