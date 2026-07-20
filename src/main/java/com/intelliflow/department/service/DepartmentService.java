package com.intelliflow.department.service;

import com.intelliflow.department.entity.Department;

import java.util.List;

public interface DepartmentService {

    Department saveDept(Department dept);

    Department getDeptById(Long id);

    List<Department> getAllDepartments();

    Department updateDept(Long id, Department dept);

    void deleteDept(Long id);
}