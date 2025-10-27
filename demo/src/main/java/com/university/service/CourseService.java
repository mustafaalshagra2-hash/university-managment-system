package com.university.service;

import com.university.demo.Course;
import com.university.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public Optional<Course> getCourseByCode(String code) {
        return courseRepository.findByCode(code);
    }

    public List<Course> getCoursesByDepartment(Long departmentId) {
        return courseRepository.findByDepartmentId(departmentId);
    }

    public List<Course> getCoursesBySemesterAndAcademicYear(String semester, String academicYear) {
        return courseRepository.findBySemesterAndAcademicYear(semester, academicYear);
    }

    public List<Course> getCoursesByInstructor(String instructor) {
        return courseRepository.findByInstructor(instructor);
    }

    @Transactional
    public Course addCourse(Course course) {
        if (courseRepository.existsByCode(course.getCode())) {
            throw new RuntimeException("Course code already exists");
        }
        return courseRepository.save(course);
    }

    @Transactional
    public Course updateCourse(Long id, Course courseDetails) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        // Update fields if they are not null
        if (courseDetails.getName() != null) {
            course.setName(courseDetails.getName());
        }
        if (courseDetails.getCode() != null && !courseDetails.getCode().equals(course.getCode())) {
            if (courseRepository.existsByCode(courseDetails.getCode())) {
                throw new RuntimeException("Course code already exists");
            }
            course.setCode(courseDetails.getCode());
        }
        if (courseDetails.getDescription() != null) {
            course.setDescription(courseDetails.getDescription());
        }
        if (courseDetails.getCredits() != null) {
            course.setCredits(courseDetails.getCredits());
        }
        if (courseDetails.getMaxCapacity() != null) {
            course.setMaxCapacity(courseDetails.getMaxCapacity());
        }
        if (courseDetails.getDepartment() != null) {
            course.setDepartment(courseDetails.getDepartment());
        }
        if (courseDetails.getSemester() != null) {
            course.setSemester(courseDetails.getSemester());
        }
        if (courseDetails.getAcademicYear() != null) {
            course.setAcademicYear(courseDetails.getAcademicYear());
        }
        if (courseDetails.getInstructor() != null) {
            course.setInstructor(courseDetails.getInstructor());
        }
        if (courseDetails.getSchedule() != null) {
            course.setSchedule(courseDetails.getSchedule());
        }
        if (courseDetails.getLocation() != null) {
            course.setLocation(courseDetails.getLocation());
        }

        return courseRepository.save(course);
    }

    public void deleteCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        courseRepository.delete(course);
    }

    public boolean isCourseFull(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        return course.getEnrollments().size() >= course.getMaxCapacity();
    }

    public List<Course> getAvailableCourses(String semester, String academicYear) {
        return courseRepository.findBySemesterAndAcademicYear(semester, academicYear).stream()
                .filter(course -> course.getEnrollments().size() < course.getMaxCapacity())
                .toList();
    }
} 