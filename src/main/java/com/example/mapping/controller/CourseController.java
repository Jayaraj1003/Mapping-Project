
package com.example.mapping.controller;

import com.example.mapping.entity.Course;
import com.example.mapping.repository.CourseRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseRepository repository;

    public CourseController(CourseRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Course> create(
            @RequestBody Course course) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(repository.save(course));
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(repository.findAll());
    }
}
