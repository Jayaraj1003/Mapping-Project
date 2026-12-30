
package com.example.mapping.service;

import com.example.mapping.dto.StudentRequest;
import com.example.mapping.dto.StudentProfileRequest;
import com.example.mapping.entity.*;
import com.example.mapping.repository.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.annotation.JsonAppend;

import java.util.List;
@Slf4j
@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;
    private final CourseRepository courseRepository;
    private final StudentProfileRepository profileRepository;

    public StudentService(
            StudentRepository studentRepository,
            DepartmentRepository departmentRepository,
            CourseRepository courseRepository,
            StudentProfileRepository profileRepository) {

        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
        this.courseRepository = courseRepository;
        this.profileRepository = profileRepository;
    }

    // Create Student with Department and Courses
    @Transactional
    public Student createStudent(StudentRequest request) {

        Department department = departmentRepository
                .findById(request.getDepartmentId())
                .orElseThrow(() ->
                        new RuntimeException("There is no Department is there"));

        Student student = new Student();

        student.setName(request.getName());
        student.setAge(request.getAge());
        student.setDepartment(department);

        if (request.getCourseIds() != null) {

            List<Course> courses = courseRepository
                    .findAllById(request.getCourseIds());

            if (courses.size() != request.getCourseIds().stream()
                    .distinct().count()) {
                throw new RuntimeException("Courses not found in student service");
            }

            student.setCourses(courses);
        }

        return studentRepository.save(student);
    }

    // Create Student Profile
    @Transactional
    public StudentProfile createProfile(
            StudentProfileRequest request) {
        Student student = studentRepository
                .findById(request.getStudentId())
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));

        if (profileRepository.findAll().stream()
                .anyMatch(p -> p.getStudent().getId() == student.getId())) {
            throw new RuntimeException("Student profile already exists");
        }

        StudentProfile profile = new StudentProfile();

        profile.setAddress(request.getAddress());
        profile.setPhoneNumber(request.getPhoneNumber());
        profile.setQualification(request.getQualification());
        profile.setStudent(student);

        return profileRepository.save(profile);
    }

    // Get all Students
    @Cacheable(value = "students", key = "#id")
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
