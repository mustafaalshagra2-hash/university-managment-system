package com.university.service;

import com.university.demo.Department;
import com.university.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Optional<Department> getDepartmentById(Long id) {
        return departmentRepository.findById(id);
    }

    public Optional<Department> getDepartmentByCode(String code) {
        return departmentRepository.findByCode(code);
    }

    public Optional<Department> getDepartmentByName(String name) {
        return departmentRepository.findByName(name);
    }

    @Transactional
    public Department addDepartment(Department department) {
        if (departmentRepository.existsByCode(department.getCode())) {
            throw new RuntimeException("Department code already exists");
        }
        if (departmentRepository.existsByName(department.getName())) {
            throw new RuntimeException("Department name already exists");
        }
        return departmentRepository.save(department);
    }

    @Transactional
    public Department updateDepartment(Long id, Department departmentDetails) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        // Update fields if they are not null
        if (departmentDetails.getName() != null && !departmentDetails.getName().equals(department.getName())) {
            if (departmentRepository.existsByName(departmentDetails.getName())) {
                throw new RuntimeException("Department name already exists");
            }
            department.setName(departmentDetails.getName());
        }
        if (departmentDetails.getCode() != null && !departmentDetails.getCode().equals(department.getCode())) {
            if (departmentRepository.existsByCode(departmentDetails.getCode())) {
                throw new RuntimeException("Department code already exists");
            }
            department.setCode(departmentDetails.getCode());
        }
        if (departmentDetails.getDescription() != null) {
            department.setDescription(departmentDetails.getDescription());
        }

        return departmentRepository.save(department);
    }

    public void deleteDepartment(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        
        // Check if department has any students or courses
        if (!department.getStudents().isEmpty()) {
            throw new RuntimeException("Cannot delete department with existing students");
        }
        if (!department.getCourses().isEmpty()) {
            throw new RuntimeException("Cannot delete department with existing courses");
        }
        
        departmentRepository.delete(department);
    }

    public int getStudentCount(Long departmentId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        return department.getStudents().size();
    }

    public int getCourseCount(Long departmentId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        return department.getCourses().size();
    }
} 