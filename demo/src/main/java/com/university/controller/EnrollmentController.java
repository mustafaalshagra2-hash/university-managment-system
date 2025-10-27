package com.university.controller;

import com.university.demo.Enrollment;
import com.university.service.EnrollmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @GetMapping
    public List<Enrollment> getAllEnrollments() {
        return enrollmentService.getAllEnrollments();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Enrollment> getEnrollmentById(@PathVariable Long id) {
        return enrollmentService.getEnrollmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/student/{studentId}")
    public List<Enrollment> getEnrollmentsByStudent(@PathVariable Long studentId) {
        return enrollmentService.getEnrollmentsByStudent(studentId);
    }

    @GetMapping("/course/{courseId}")
    public List<Enrollment> getEnrollmentsByCourse(@PathVariable Long courseId) {
        return enrollmentService.getEnrollmentsByCourse(courseId);
    }

    @GetMapping("/student/{studentId}/semester/{semester}/year/{academicYear}")
    public List<Enrollment> getEnrollmentsByStudentAndSemester(
            @PathVariable Long studentId,
            @PathVariable String semester,
            @PathVariable String academicYear) {
        return enrollmentService.getEnrollmentsByStudentAndSemester(studentId, semester, academicYear);
    }

    @GetMapping("/course/{courseId}/status/{status}")
    public List<Enrollment> getEnrollmentsByCourseAndStatus(
            @PathVariable Long courseId,
            @PathVariable String status) {
        return enrollmentService.getEnrollmentsByCourseAndStatus(courseId, status);
    }

    @PostMapping("/enroll")
    public ResponseEntity<Enrollment> enrollStudent(
            @RequestParam Long studentId,
            @RequestParam Long courseId,
            @RequestParam String semester,
            @RequestParam String academicYear) {
        try {
            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId, semester, academicYear);
            return ResponseEntity.ok(enrollment);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Enrollment> updateEnrollment(@PathVariable Long id, @Valid @RequestBody Enrollment enrollment) {
        try {
            Enrollment updatedEnrollment = enrollmentService.updateEnrollment(id, enrollment);
            return ResponseEntity.ok(updatedEnrollment);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{id}/drop")
    public ResponseEntity<Void> dropEnrollment(@PathVariable Long id) {
        try {
            enrollmentService.dropEnrollment(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<Void> completeEnrollment(
            @PathVariable Long id,
            @RequestParam String grade,
            @RequestParam Double score) {
        try {
            enrollmentService.completeEnrollment(id, grade, score);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{id}/fail")
    public ResponseEntity<Void> failEnrollment(@PathVariable Long id) {
        try {
            enrollmentService.failEnrollment(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/student/{studentId}/gpa")
    public ResponseEntity<Double> calculateStudentGPA(@PathVariable Long studentId) {
        try {
            double gpa = enrollmentService.calculateStudentGPA(studentId);
            return ResponseEntity.ok(gpa);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
} 