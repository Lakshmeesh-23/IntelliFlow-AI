package com.intelliflow.employee.service;

import com.intelliflow.department.entity.Department;
import com.intelliflow.department.repository.DepartmentRepository;
import com.intelliflow.employee.dto.EmployeeDTO;
import com.intelliflow.employee.entity.Employee;
import com.intelliflow.employee.repository.EmployeeRepository;
import com.intelliflow.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {


    private final EmployeeRepository repository;

    private final DepartmentRepository departmentRepository;


    @Override
    public Employee createEmployee(EmployeeDTO dto) {

        Employee employee = Employee.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .designation(dto.getDesignation())
                .salary(dto.getSalary())
                .joiningDate(dto.getJoiningDate())
                .status(dto.getStatus())
                .build();


        if(dto.getDepartmentId()!=null){

            Department department =
                    departmentRepository.findById(dto.getDepartmentId())
                            .orElseThrow(() ->
                                    new ResourceNotFoundException(
                                            "Department not found"));

            employee.setDepartment(department);
        }


        return repository.save(employee);
    }



    @Override
    public List<Employee> getAllEmployees() {

        return repository.findAll();
    }



    @Override
    public Employee getEmployeeById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with id : " + id));
    }



    @Override
    public Employee updateEmployee(Long id, EmployeeDTO dto) {


        Employee employee = getEmployeeById(id);


        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setDesignation(dto.getDesignation());
        employee.setSalary(dto.getSalary());
        employee.setJoiningDate(dto.getJoiningDate());
        employee.setStatus(dto.getStatus());


        if(dto.getDepartmentId()!=null){

            Department department =
                    departmentRepository.findById(dto.getDepartmentId())
                            .orElseThrow(() ->
                                    new ResourceNotFoundException(
                                            "Department not found"));


            employee.setDepartment(department);
        }


        return repository.save(employee);
    }



    @Override
    public void deleteEmployee(Long id) {


        Employee employee = getEmployeeById(id);

        repository.delete(employee);
    }

}