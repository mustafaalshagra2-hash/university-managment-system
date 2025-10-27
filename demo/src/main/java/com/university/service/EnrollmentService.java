package com.university.service;

import com.university.demo.Student;
import com.university.demo.Course;
import com.university.demo.Enrollment;
import com.university.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public Optional<Enrollment> getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id);
    }

    public List<Enrollment> getEnrollmentsByStudent(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    public List<Enrollment> getEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }

    public List<Enrollment> getEnrollmentsByStudentAndSemester(Long studentId, String semester, String academicYear) {
        return enrollmentRepository.findByStudentIdAndSemesterAndAcademicYear(studentId, semester, academicYear);
    }

    public List<Enrollment> getEnrollmentsByCourseAndStatus(Long courseId, String status) {
        return enrollmentRepository.findByCourseIdAndStatus(courseId, status);
    }

    @Transactional
    public Enrollment enrollStudent(Long studentId, Long courseId, String semester, String academicYear) {
        // Check if student exists
        Student student = studentService.getStudentById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Check if course exists
        Course course = courseService.getCourseById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        // Check if student is already enrolled in the course
        if (enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw new RuntimeException("Student is already enrolled in this course");
        }

        // Check if course is full
        if (courseService.isCourseFull(courseId)) {
            throw new RuntimeException("Course is already full");
        }

        // Create new enrollment
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollmentDate(LocalDateTime.now());
        enrollment.setStatus("ENROLLED");
        enrollment.setSemester(semester);
        enrollment.setAcademicYear(academicYear);

        return enrollmentRepository.save(enrollment);
    }

    @Transactional
    public Enrollment updateEnrollment(Long id, Enrollment enrollmentDetails) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        // Update fields if they are not null
        if (enrollmentDetails.getGrade() != null) {
            enrollment.setGrade(enrollmentDetails.getGrade());
        }
        if (enrollmentDetails.getScore() != null) {
            enrollment.setScore(enrollmentDetails.getScore());
        }
        if (enrollmentDetails.getStatus() != null) {
            enrollment.setStatus(enrollmentDetails.getStatus());
        }
        if (enrollmentDetails.getNotes() != null) {
            enrollment.setNotes(enrollmentDetails.getNotes());
        }

        return enrollmentRepository.save(enrollment);
    }

    @Transactional
    public void dropEnrollment(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        
        enrollment.setStatus("DROPPED");
        enrollmentRepository.save(enrollment);
    }

    @Transactional
    public void completeEnrollment(Long id, String grade, Double score) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        
        enrollment.setStatus("COMPLETED");
        enrollment.setGrade(grade);
        enrollment.setScore(score);
        enrollmentRepository.save(enrollment);
    }

    @Transactional
    public void failEnrollment(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        
        enrollment.setStatus("FAILED");
        enrollmentRepository.save(enrollment);
    }

    public double calculateStudentGPA(Long studentId) {
        List<Enrollment> completedEnrollments = enrollmentRepository.findByStudentId(studentId).stream()
                .filter(e -> "COMPLETED".equals(e.getStatus()) && e.getScore() != null)
                .toList();

        if (completedEnrollments.isEmpty()) {
            return 0.0;
        }

        double totalPoints = 0.0;
        int totalCredits = 0;

        for (Enrollment enrollment : completedEnrollments) {
            totalPoints += enrollment.getScore() * enrollment.getCourse().getCredits();
            totalCredits += enrollment.getCourse().getCredits();
        }

        return totalCredits > 0 ? totalPoints / totalCredits : 0.0;
    }
} 