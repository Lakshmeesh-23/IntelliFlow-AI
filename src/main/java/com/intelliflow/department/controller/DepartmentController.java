package com.intelliflow.department.controller;

import com.intelliflow.department.entity.Department;
import com.intelliflow.department.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService service;

    @PostMapping
    public Department saveDept(@RequestBody Department dept) {
        return service.saveDept(dept);
    }

    @GetMapping("/{id}")
    public Department getDeptById(@PathVariable Long id) {
        return service.getDeptById(id);
    }

    @GetMapping
    public List<Department> getAllDepartments() {
        return service.getAllDepartments();
    }

    @PutMapping("/{id}")
    public Department updateDept(@PathVariable Long id,
                                 @RequestBody Department dept) {
        return service.updateDept(id, dept);
    }

    @DeleteMapping("/{id}")
    public String deleteDept(@PathVariable Long id) {

        service.deleteDept(id);

        return "Department deleted successfully";
    }
}