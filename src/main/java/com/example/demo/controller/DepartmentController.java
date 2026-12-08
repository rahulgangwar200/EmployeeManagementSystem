
package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.service.DepartmentService;
import com.example.demo.entity.Department;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    // Display All Departments
    @GetMapping
    public String getAllDepartments(Model model) {
    	model.addAttribute("activePage", "departments");

        model.addAttribute(
                "departments",
                departmentService.getAllDepartments()
        );

        return "department";
    }
    
    @GetMapping("/new")
    public String showAddDepartmentForm(Model model) {
    	model.addAttribute("activePage", "departments");
        model.addAttribute("department", new Department());
        return "add-department";
    }
    
 // Save Department

@PostMapping
public String saveDepartment(
        @ModelAttribute Department department,
        Model model,
        RedirectAttributes redirectAttributes) {

    try {
        departmentService.addDepartment(department);

        redirectAttributes.addFlashAttribute(
                "success",
                "Department added successfully!"
        );

        return "redirect:/departments";

    } catch (IllegalArgumentException e) {

        model.addAttribute("error", e.getMessage());

        return "add-department";
    }
}

@GetMapping("/edit/{id}")
public String showEditDepartmentForm(
        @PathVariable Long id,
        Model model) {
	
	model.addAttribute("activePage", "departments");

    Department department = departmentService.getDepartmentById(id);

    model.addAttribute("department", department);

    return "edit-department";
}


@PostMapping("/update")
public String updateDepartment(
        @ModelAttribute Department department,
        Model model,
        RedirectAttributes redirectAttributes) {

    try {
        departmentService.updateDepartment(department);

        redirectAttributes.addFlashAttribute(
                "success",
                "Department updated successfully!"
        );

        return "redirect:/departments";

    } catch (IllegalArgumentException e) {

        model.addAttribute("error", e.getMessage());
        model.addAttribute("department", department);

        return "edit-department";
    }
}

@PostMapping("/delete/{id}")
public String deleteDepartment(
        @PathVariable Long id,
        RedirectAttributes redirectAttributes) {

    departmentService.deleteDepartment(id);

    redirectAttributes.addFlashAttribute(
            "success",
            "Department deleted successfully!"
    );

    return "redirect:/departments";
}

}
