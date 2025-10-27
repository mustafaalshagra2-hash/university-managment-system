package com.university.repository;

import com.university.demo.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudentId(Long studentId);
    List<Enrollment> findByCourseId(Long courseId);
    List<Enrollment> findByStudentIdAndSemesterAndAcademicYear(Long studentId, String semester, String academicYear);
    List<Enrollment> findByCourseIdAndStatus(Long courseId, String status);
    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
}
