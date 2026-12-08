package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.entity.Employee;
import com.example.demo.service.DepartmentService;
import com.example.demo.service.EmployeeService;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.PathVariable;
@Controller
public class EmployeePageController { 

    private final EmployeeService employeeService;
    private final DepartmentService departmentService;

    public EmployeePageController(
            EmployeeService employeeService,
            DepartmentService departmentService) {

        this.employeeService = employeeService;
        this.departmentService = departmentService;
    }

    @GetMapping("/employees")
    public String getAllEmployees(
            @RequestParam(required = false) String keyword,
            Model model) {
    	model.addAttribute("activePage", "employees");

        if (keyword != null && !keyword.trim().isEmpty()) {
            model.addAttribute(
                    "employees",
                    employeeService.searchEmployees(keyword.trim())
            );
        } else {
            model.addAttribute(
                    "employees",
                    employeeService.getAllEmployees()
            );
        }

        model.addAttribute("keyword", keyword);

        return "employees";
    }
    
    @GetMapping("/employees/new")
    public String showAddEmployeeForm(Model model) {
    	model.addAttribute("activePage", "employees");

        model.addAttribute("employee", new Employee());

        model.addAttribute(
                "departments",
                departmentService.getAllDepartments()
        );

        return "add-employee";
    }
    
    @PostMapping("/employees")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") Employee employee,
            BindingResult result,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "add-employee";
        }

        employeeService.saveEmployee(employee);

        redirectAttributes.addFlashAttribute(
                "success",
                "Employee added successfully!"
        );

        return "redirect:/employees";
    }
    
    ///edit employee
    @GetMapping("/employees/edit/{id}")
    public String showEditEmployeeForm(
            @PathVariable Long id,
            Model model) {
    	
    	model.addAttribute("activePage", "employees");

        Employee employee = employeeService.getEmployeeById(id);

        model.addAttribute("employee", employee);

        model.addAttribute(
                "departments",
                departmentService.getAllDepartments()
        );

        return "edit-employee";
    }
    
    
    @PostMapping("/employees/update")
    public String updateEmployee(
            @Valid @ModelAttribute("employee") Employee employee,
            BindingResult result,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "edit-employee";
        }

        employeeService.updateEmployee(employee.getId(), employee);

        redirectAttributes.addFlashAttribute(
                "success",
                "Employee updated successfully!"
        );

        return "redirect:/employees";
    }
    
    @PostMapping("/employees/delete/{id}")
    public String deleteEmployee(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        employeeService.deleteEmployee(id);

        redirectAttributes.addFlashAttribute(
                "success",
                "Employee deleted successfully!"
        );

        return "redirect:/employees";
    }
}