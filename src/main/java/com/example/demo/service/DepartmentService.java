
package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Department;
import com.example.demo.repository.DepartmentRepository;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    // Add Department

public Department addDepartment(Department department) {

    if (departmentRepository.existsByDepartmentName(
            department.getDepartmentName().trim())) {

        throw new IllegalArgumentException(
                "Department already exists!"
        );
    }

    department.setDepartmentName(
            department.getDepartmentName().trim()
    );

    return departmentRepository.save(department);
}

    // Get All Departments
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }
    ///Update employee 
    public Department getDepartmentById(Long id) {

        return departmentRepository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException("Department not found with ID: " + id)
                );
    }
    
    
    public Department updateDepartment(Department department) {

        Department existingDepartment = getDepartmentById(
                department.getId()
        );

        String departmentName = department.getDepartmentName().trim();

        if (departmentRepository.existsByDepartmentNameAndIdNot(
                departmentName,
                department.getId())) {

            throw new IllegalArgumentException(
                    "Department name already exists!"
            );
        }

        existingDepartment.setDepartmentName(departmentName);
        existingDepartment.setDescription(department.getDescription());
        existingDepartment.setStatus(department.getStatus());

        return departmentRepository.save(existingDepartment);
    }
    
    public void deleteDepartment(Long id) {

        Department department = getDepartmentById(id);

        departmentRepository.delete(department);
    }
}
