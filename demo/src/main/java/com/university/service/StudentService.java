package com.university.service;

import com.university.demo.Student;
import com.university.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Optional<Student> getStudentByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    public Optional<Student> getStudentByStudentId(String studentId) {
        return studentRepository.findByStudentId(studentId);
    }

    @Transactional
    public Student addStudent(Student student) {
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        if (studentRepository.existsByStudentId(student.getStudentId())) {
            throw new RuntimeException("Student ID already exists");
        }
        return studentRepository.save(student);
    }

    @Transactional
    public Student updateStudent(Long id, Student studentDetails) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Update fields if they are not null
        if (studentDetails.getName() != null) {
            student.setName(studentDetails.getName());
        }
        if (studentDetails.getEmail() != null && !studentDetails.getEmail().equals(student.getEmail())) {
            if (studentRepository.existsByEmail(studentDetails.getEmail())) {
                throw new RuntimeException("Email already exists");
            }
            student.setEmail(studentDetails.getEmail());
        }
        if (studentDetails.getPhoneNumber() != null) {
            student.setPhoneNumber(studentDetails.getPhoneNumber());
        }
        if (studentDetails.getAddress() != null) {
            student.setAddress(studentDetails.getAddress());
        }
        if (studentDetails.getDateOfBirth() != null) {
            student.setDateOfBirth(studentDetails.getDateOfBirth());
        }
        if (studentDetails.getDepartment() != null) {
            student.setDepartment(studentDetails.getDepartment());
        }
        if (studentDetails.getMajor() != null) {
            student.setMajor(studentDetails.getMajor());
        }
        if (studentDetails.getYearOfStudy() != null) {
            student.setYearOfStudy(studentDetails.getYearOfStudy());
        }
        if (studentDetails.getGpa() != null) {
            student.setGpa(studentDetails.getGpa());
        }

        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        studentRepository.delete(student);
    }

    public List<Student> getStudentsByDepartment(Long departmentId) {
        return studentRepository.findAll().stream()
                .filter(student -> student.getDepartment() != null && 
                        student.getDepartment().getId().equals(departmentId))
                .toList();
    }

    public List<Student> getStudentsByMajor(String major) {
        return studentRepository.findAll().stream()
                .filter(student -> student.getMajor() != null && 
                        student.getMajor().equals(major))
                .toList();
    }

    public List<Student> getStudentsByYearOfStudy(Integer year) {
        return studentRepository.findAll().stream()
                .filter(student -> student.getYearOfStudy() != null && 
                        student.getYearOfStudy().equals(year))
                .toList();
    }
}
