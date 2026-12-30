
package com.example.mapping.controller;

import com.example.mapping.dto.StudentProfileRequest;
import com.example.mapping.entity.StudentProfile;
import com.example.mapping.service.StudentService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profiles")
public class StudentProfileController {

    private final StudentService studentService;

    public StudentProfileController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentProfile> createProfile(
            @RequestBody StudentProfileRequest request) {

        System.out.println("hi");
        StudentProfile profile =
                studentService.createProfile(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(profile);
    }
}
