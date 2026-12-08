package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Employee;

@Repository
public interface EmpRepository extends JpaRepository<Employee,Long>{
	List<Employee> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrDepartmentContainingIgnoreCaseOrDesignationContainingIgnoreCase(
	        String firstName,
	        String lastName,
	        String email,
	        String department,
	        String designation
	);
	
	long countByStatus(String status);
	
	long countByDepartment(String department);
	
	List<Employee> findTop5ByOrderByIdDesc();
	
	List<Employee> findByStatusIgnoreCase(String status);
	
	Optional<Employee> findByEmployeeCode(String employeeCode);
}
