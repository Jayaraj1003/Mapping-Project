
package com.example.mapping.controller;

import com.example.mapping.dto.StudentRequest;
import com.example.mapping.service.StudentService;
import com.example.mapping.entity.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(
            @RequestBody StudentRequest request) {
        Student student = studentService.createStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(student);
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        log.info("get message ");
        System.out.println("Hi");
        System.out.println("java");
        return ResponseEntity.ok(studentService.getAllStudents());
    }

}
