
package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.service.ReportService;

@Controller
public class DashboardController {

    private final ReportService reportService;

    public DashboardController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
    	
    	model.addAttribute("activePage", "dashboard");

        // Employee Statistics
        model.addAttribute("totalEmployees",
                reportService.getTotalEmployees());

        model.addAttribute("activeEmployees",
                reportService.getActiveEmployees());

        model.addAttribute("inactiveEmployees",
                reportService.getInactiveEmployees());

        // Department Statistics
        model.addAttribute("totalDepartments",
                reportService.getTotalDepartments());

        model.addAttribute("departmentReport",
                reportService.getDepartmentWiseEmployeeCount());

        // Today's Attendance
        model.addAttribute("todayPresent",
                reportService.getTodayPresentCount());

        model.addAttribute("todayAbsent",
                reportService.getTodayAbsentCount());

        model.addAttribute("todayAttendance",
                reportService.getTodayAttendanceCount());

        model.addAttribute("attendancePercentage",
                reportService.getTodayAttendancePercentage());

        // Recent Employees
        model.addAttribute("recentEmployees",
                reportService.getRecentEmployees());
        
        

        return "dashboard";
    }
}

