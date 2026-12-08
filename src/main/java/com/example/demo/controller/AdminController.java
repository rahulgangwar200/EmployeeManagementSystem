
package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Admin;
import com.example.demo.service.AdminService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    

@PostMapping("/register")
public String registerAdmin(
        @RequestParam String name,
        @RequestParam String username,
        @RequestParam String email,
        @RequestParam String password,
        @RequestParam String confirmPassword,
        org.springframework.ui.Model model) {

    if (!password.equals(confirmPassword)) {
        model.addAttribute("error", "Passwords do not match!");
        return "register";
    }

    Admin admin = new Admin();

    admin.setName(name);
    admin.setUsername(username);
    admin.setEmail(email);
    admin.setPassword(password);

    String result = adminService.registerAdmin(admin);

    if (!result.equals("Admin registered successfully!")) {
        model.addAttribute("error", result);
        return "register";
    }

    return "redirect:/login?registered";
}

}


