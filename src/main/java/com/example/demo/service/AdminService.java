
package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.entity.Admin;
import com.example.demo.repository.AdminRepository;

@Service
public class AdminService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(AdminRepository adminRepository,
                        PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Admin Registration
    public String registerAdmin(Admin admin) {

        if (adminRepository.count() > 0) {
            return "Admin registration is already closed!";
        }

        if (adminRepository.existsByUsername(admin.getUsername())) {
            return "Username already exists!";
        }

        if (adminRepository.existsByEmail(admin.getEmail())) {
            return "Email already exists!";
        }

        admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        admin.setAdminSlot("PRIMARY_ADMIN");

        try {
            adminRepository.save(admin);
            return "Admin registered successfully!";
        } catch (DataIntegrityViolationException e) {
            return "Admin registration is already closed or details already exist!";
        }
    }

    // Get Admin Profile
    public Admin getAdminByUsername(String username) {
        return adminRepository.findByUsername(username);
    }

    // Update Admin Profile
    public String updateProfile(Long id, String name,
                                String username, String email) {

        Admin admin = adminRepository.findById(id).orElse(null);

        if (admin == null) {
            return "Admin not found!";
        }

        Admin existingUsername = adminRepository.findByUsername(username);

        if (existingUsername != null &&
                !existingUsername.getId().equals(id)) {
            return "Username already exists!";
        }

        if (adminRepository.existsByEmail(email)) {
            Admin existingEmail = adminRepository.findAll()
                    .stream()
                    .filter(a -> a.getEmail().equalsIgnoreCase(email))
                    .findFirst()
                    .orElse(null);

            if (existingEmail != null &&
                    !existingEmail.getId().equals(id)) {
                return "Email already exists!";
            }
        }

        admin.setName(name);
        admin.setUsername(username);
        admin.setEmail(email);

        adminRepository.save(admin);

        return "Profile updated successfully!";
    }

    // Change Admin Password
    public String changePassword(Long id, String currentPassword,
                                 String newPassword) {

        Admin admin = adminRepository.findById(id).orElse(null);

        if (admin == null) {
            return "Admin not found!";
        }

        if (!passwordEncoder.matches(currentPassword, admin.getPassword())) {
            return "Current password is incorrect!";
        }

        if (passwordEncoder.matches(newPassword, admin.getPassword())) {
            return "New password must be different from current password!";
        }

        admin.setPassword(passwordEncoder.encode(newPassword));

        adminRepository.save(admin);

        return "Password changed successfully!";
    }
}
