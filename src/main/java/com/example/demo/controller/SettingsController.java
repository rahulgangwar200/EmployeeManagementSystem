
package com.example.demo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.Admin;
import com.example.demo.service.AdminService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class SettingsController {

    private final AdminService adminService;
    private final UserDetailsService userDetailsService;
    private final SecurityContextRepository securityContextRepository;

    public SettingsController(
            AdminService adminService,
            UserDetailsService userDetailsService,
            SecurityContextRepository securityContextRepository) {
        this.adminService = adminService;
        this.userDetailsService = userDetailsService;
        this.securityContextRepository = securityContextRepository;
    }

    @GetMapping("/settings")
    public String showSettings(Model model, Authentication authentication) {

        Admin admin = adminService.getAdminByUsername(
                authentication.getName());

        model.addAttribute("admin", admin);
        model.addAttribute("activePage", "settings");

        return "settings";
    }

    @PostMapping("/settings/profile/update")
    public String updateProfile(
            @RequestParam Long id,
            @RequestParam String name,
            @RequestParam String username,
            @RequestParam String email,
            Authentication authentication,
            HttpServletRequest request,
            HttpServletResponse response,
            RedirectAttributes redirectAttributes) {

        String result = adminService.updateProfile(
                id, name, username, email);

        if (result.equals("Profile updated successfully!")) {

            UserDetails updatedUser =
                    userDetailsService.loadUserByUsername(username);

            Authentication newAuthentication =
                    new UsernamePasswordAuthenticationToken(
                            updatedUser,
                            authentication.getCredentials(),
                            updatedUser.getAuthorities());

            SecurityContextHolder.getContext()
                    .setAuthentication(newAuthentication);

            securityContextRepository.saveContext(
                    SecurityContextHolder.getContext(),
                    request,
                    response);

            redirectAttributes.addFlashAttribute("success", result);

        } else {
            redirectAttributes.addFlashAttribute("error", result);
        }

        return "redirect:/settings";
    }

    @PostMapping("/settings/password/change")
    public String changePassword(
            @RequestParam Long id,
            @RequestParam String currentPassword,
            @RequestParam String newPassword,
            @RequestParam String confirmPassword,
            RedirectAttributes redirectAttributes) {

        if (!newPassword.equals(confirmPassword)) {
            redirectAttributes.addFlashAttribute(
                    "error", "New passwords do not match!");
            return "redirect:/settings";
        }

        String result = adminService.changePassword(
                id, currentPassword, newPassword);

        if (result.equals("Password changed successfully!")) {
            redirectAttributes.addFlashAttribute("success", result);
        } else {
            redirectAttributes.addFlashAttribute("error", result);
        }

        return "redirect:/settings";
    }
}

