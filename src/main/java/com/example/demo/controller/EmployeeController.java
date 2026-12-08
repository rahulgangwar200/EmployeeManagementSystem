package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
  private final EmployeeService employeeService;
  
  
  public EmployeeController(EmployeeService employeeService) {
	  this.employeeService = employeeService;
	  
	  
  }
  
  //AddEmployee
  
  @PostMapping
  public Employee addEmployee(@Valid @RequestBody Employee employee) {
	  return employeeService.saveEmployee(employee);
  }
  
  //Get All Employee
  
  @GetMapping
  public List<Employee>getAllEmployees(){
	  return employeeService.getAllEmployees();
  }
  
  @GetMapping("/{id}")
  public Employee getEmployeeById(@PathVariable Long id) {
      return employeeService.getEmployeeById(id);
  }
  
  //Delete Employee
  @DeleteMapping("/{id}")
  public void deleteEmployee(@PathVariable Long id) {
	  employeeService.deleteEmployee(id);  
  }
  
  //update Employee
  
  @PutMapping("/{id}")
  public Employee updateEmployee(
          @PathVariable Long id,
          @Valid @RequestBody Employee employee) {

      return employeeService.updateEmployee(id, employee);
  }
  
  
  
}
