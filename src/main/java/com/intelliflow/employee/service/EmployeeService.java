package com.intelliflow.employee.service;

import com.intelliflow.employee.dto.EmployeeDTO;
import com.intelliflow.employee.entity.Employee;

import java.util.List;

public interface EmployeeService {

    Employee createEmployee(EmployeeDTO employeeDTO);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee updateEmployee(Long id, EmployeeDTO employeeDTO);

    void deleteEmployee(Long id);
}