
package com.example.demo.controller;

import java.time.YearMonth;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.service.ReportService;

@Controller
public class ReportsController {

    private final ReportService reportService;

    public ReportsController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/reports")
    public String showReports(
            @RequestParam(required = false) String month,
            Model model) {
    	
    	model.addAttribute("activePage", "reports");

        model.addAttribute("totalEmployees",
                reportService.getTotalEmployees());

        model.addAttribute("totalDepartments",
                reportService.getTotalDepartments());

        model.addAttribute("totalAttendance",
                reportService.getTotalAttendanceRecords());

        model.addAttribute("activeEmployees",
                reportService.getActiveEmployees());

        model.addAttribute("inactiveEmployees",
                reportService.getInactiveEmployees());

        model.addAttribute("presentCount",
                reportService.getPresentCount());

        model.addAttribute("absentCount",
                reportService.getAbsentCount());

        model.addAttribute("halfDayCount",
                reportService.getHalfDayCount());

        model.addAttribute("leaveCount",
                reportService.getLeaveCount());

        model.addAttribute("departmentReport",
                reportService.getDepartmentWiseEmployeeCount());

        YearMonth selectedMonth = (month == null || month.isBlank())
                ? YearMonth.now()
                : YearMonth.parse(month);

        model.addAttribute("monthlyReport",
                reportService.getMonthlyAttendanceReport(selectedMonth));

        model.addAttribute("selectedMonth", selectedMonth.toString());

        return "reports";
    }
}
