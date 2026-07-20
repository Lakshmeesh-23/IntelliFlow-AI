package com.intelliflow.department.service;

import com.intelliflow.department.entity.Department;
import com.intelliflow.department.repository.DepartmentRepository;
import com.intelliflow.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository repository;

    @Override
    public Department saveDept(Department dept) {
        return repository.save(dept);
    }

    @Override
    public Department getDeptById(Long id) {

        if (id == null) {
            throw new IllegalArgumentException("Id cannot be null");
        }

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found with id : " + id));
    }

    @Override
    public List<Department> getAllDepartments() {
        return repository.findAll();
    }

    @Override
    public Department updateDept(Long id, Department dept) {

        Department existingDept = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found with id : " + id));

        existingDept.setDeptName(dept.getDeptName());
        existingDept.setDeptCode(dept.getDeptCode());
        existingDept.setDeptDescription(dept.getDeptDescription());

        return repository.save(existingDept);
    }

    @Override
    public void deleteDept(Long id) {

        Department department = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found with id : " + id));

        repository.delete(department);
    }
}