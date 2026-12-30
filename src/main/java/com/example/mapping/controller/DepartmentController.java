package com.example.mapping.controller;

import com.example.mapping.dto.DepartmentRequest;
import com.example.mapping.entity.Department;
import com.example.mapping.repository.DepartmentRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentRepository departmentRepository;

    public DepartmentController(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    // Create Department
    @PostMapping
    public ResponseEntity<Department> create(
            @RequestBody DepartmentRequest request) {

        Department department = new Department();

        department.setDepartment(request.getDepartment());

        Department savedDepartment =
                departmentRepository.save(department);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedDepartment);
    }

    // Get All Departments
    @GetMapping
    public ResponseEntity<List<Department>> getAll() {

        List<Department> departments =
                departmentRepository.findAll();

        return ResponseEntity.ok(departments);
    }
}