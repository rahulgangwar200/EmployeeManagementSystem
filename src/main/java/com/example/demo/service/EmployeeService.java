
package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmpRepository;
import com.example.demo.exception.EmployeeNotFoundException;

@Service
public class EmployeeService {

    private final EmpRepository employeeRepository;

    // Constructor Injection
    public EmployeeService(EmpRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Add Employee + Auto Generate Employee Code
    public Employee saveEmployee(Employee employee) {

        // First save: Database generates internal ID
        Employee savedEmployee = employeeRepository.save(employee);

        // Generate Employee Code using generated ID
        if (savedEmployee.getEmployeeCode() == null ||
                savedEmployee.getEmployeeCode().isBlank()) {

            String employeeCode = String.format(
                    "EMP%03d", savedEmployee.getId()
            );

            savedEmployee.setEmployeeCode(employeeCode);
        }

        // Second save: Store generated Employee Code
        return employeeRepository.save(savedEmployee);
    }

    // Get All Employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Get Employee By ID
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found with id: " + id
                        )
                );
    }

    // Delete Employee
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    // Update Employee
    public Employee updateEmployee(Long id, Employee updatedEmployee) {

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found with id: " + id
                        )
                );

        existingEmployee.setFirstName(updatedEmployee.getFirstName());
        existingEmployee.setLastName(updatedEmployee.getLastName());
        existingEmployee.setEmail(updatedEmployee.getEmail());
        existingEmployee.setPhone(updatedEmployee.getPhone());
        existingEmployee.setDepartment(updatedEmployee.getDepartment());
        existingEmployee.setDesignation(updatedEmployee.getDesignation());
        existingEmployee.setSalary(updatedEmployee.getSalary());
        existingEmployee.setJoiningDate(updatedEmployee.getJoiningDate());
        existingEmployee.setStatus(updatedEmployee.getStatus());

        // Employee Code remains unchanged
        if (existingEmployee.getEmployeeCode() == null ||
                existingEmployee.getEmployeeCode().isBlank()) {

            existingEmployee.setEmployeeCode(
                    String.format("EMP%03d", existingEmployee.getId())
            );
        }

        return employeeRepository.save(existingEmployee);
    }

    // Search Employee
    public List<Employee> searchEmployees(String keyword) {

        return employeeRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrDepartmentContainingIgnoreCaseOrDesignationContainingIgnoreCase(
                        keyword, keyword, keyword, keyword, keyword
                );
    }

    // Get Active Employees
    public List<Employee> getActiveEmployees() {
        return employeeRepository.findByStatusIgnoreCase("Active");
    }
}
