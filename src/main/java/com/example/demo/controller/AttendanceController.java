
package com.example.demo.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.Attendance;
import com.example.demo.entity.Employee;
import com.example.demo.service.AttendanceService;
import com.example.demo.service.EmployeeService;

import com.example.demo.dto.BulkAttendanceDTO;
import com.example.demo.dto.BulkAttendanceForm;
import com.example.demo.dto.BulkAttendanceResult;

import org.springframework.beans.factory.annotation.Value;

@Controller
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final EmployeeService employeeService;

    public AttendanceController(
            AttendanceService attendanceService,
            EmployeeService employeeService) {

        this.attendanceService = attendanceService;
        this.employeeService = employeeService;
    }

   


@GetMapping("/attendance")
public String getAllAttendance(
        @RequestParam(required = false) String keyword,
        @RequestParam(required = false) Long employeeId,
        Model model) {
	
	model.addAttribute("activePage", "attendance");

    model.addAttribute("employees", employeeService.getAllEmployees());

    if (employeeId != null) {
        model.addAttribute("attendances",
                attendanceService.getAttendanceByEmployee(employeeId));
    } else if (keyword != null && !keyword.trim().isEmpty()) {
        model.addAttribute("attendances",
                attendanceService.searchAttendanceByEmployeeName(keyword));
    } else {
        model.addAttribute("attendances",
                attendanceService.getAllAttendance());
    }

    model.addAttribute("keyword", keyword);
    model.addAttribute("selectedEmployeeId", employeeId);

    return "attendance";
}



    @GetMapping("/attendance/mark")
    public String showMarkAttendanceForm(Model model) {
    	model.addAttribute("activePage", "attendance");

        model.addAttribute("attendance", new Attendance());
        model.addAttribute("employees", employeeService.getAllEmployees());

        return "mark-attendance";
    }

    @PostMapping("/attendance")
    public String saveAttendance(
            @ModelAttribute("attendance") Attendance attendance,
            RedirectAttributes redirectAttributes,
            Model model) {

        try {
            attendanceService.markAttendance(attendance);

            redirectAttributes.addFlashAttribute(
                    "success", "Attendance marked successfully!");

            return "redirect:/attendance";

        } catch (RuntimeException ex) {

            model.addAttribute("employees", employeeService.getAllEmployees());
            model.addAttribute("error", ex.getMessage());

            return "mark-attendance";
        }
    }

    @GetMapping("/attendance/filter")
    public String filterAttendance(
            @RequestParam("date") LocalDate date,
            Model model) {
    	
    	model.addAttribute("activePage", "attendance");

        model.addAttribute("employees", employeeService.getAllEmployees());
        model.addAttribute("attendances",
                attendanceService.getAttendanceByDate(date));
        model.addAttribute("selectedDate", date);

        return "attendance";
    }

    // Employee attendance calendar
    @GetMapping("/attendance/employee/{employeeId}")
    public String getEmployeeAttendance(
            @PathVariable Long employeeId,
            @RequestParam(required = false) String month,
            Model model) {
    	model.addAttribute("activePage", "attendance");
        YearMonth selectedMonth = (month == null || month.isBlank())
                ? YearMonth.now()
                : YearMonth.parse(month);

        model.addAttribute("previousMonth",
                selectedMonth.minusMonths(1).toString());

        model.addAttribute("nextMonth",
                selectedMonth.plusMonths(1).toString());

        List<Attendance> records =
                attendanceService.getAttendanceByEmployee(employeeId);

        Map<Integer, String> attendanceMap = new HashMap<>();

        for (Attendance record : records) {
            if (YearMonth.from(record.getAttendanceDate())
                    .equals(selectedMonth)) {

                attendanceMap.put(
                        record.getAttendanceDate().getDayOfMonth(),
                        record.getStatus());
            }
        }

        long totalPresent = records.stream()
                .filter(a -> YearMonth.from(a.getAttendanceDate())
                        .equals(selectedMonth))
                .filter(a -> "Present".equalsIgnoreCase(a.getStatus()))
                .count();

        long totalAbsent = records.stream()
                .filter(a -> YearMonth.from(a.getAttendanceDate())
                        .equals(selectedMonth))
                .filter(a -> "Absent".equalsIgnoreCase(a.getStatus()))
                .count();

        long totalHalfDay = records.stream()
                .filter(a -> YearMonth.from(a.getAttendanceDate())
                        .equals(selectedMonth))
                .filter(a -> "Half Day".equalsIgnoreCase(a.getStatus()))
                .count();

        long totalLeave = records.stream()
                .filter(a -> YearMonth.from(a.getAttendanceDate())
                        .equals(selectedMonth))
                .filter(a -> "Leave".equalsIgnoreCase(a.getStatus()))
                .count();

        double attendancePercentage =
                totalPresent + totalAbsent + totalHalfDay == 0
                ? 0
                : (totalPresent + (totalHalfDay * 0.5))
                  / (totalPresent + totalAbsent + totalHalfDay) * 100;

        model.addAttribute("totalPresent", totalPresent);
        model.addAttribute("totalAbsent", totalAbsent);
        model.addAttribute("totalHalfDay", totalHalfDay);
        model.addAttribute("totalLeave", totalLeave);
        model.addAttribute("attendancePercentage", attendancePercentage);

        model.addAttribute("employee",
                employeeService.getEmployeeById(employeeId));

        model.addAttribute("attendanceMap", attendanceMap);
        model.addAttribute("selectedMonth", selectedMonth.toString());
        model.addAttribute("daysInMonth", selectedMonth.lengthOfMonth());
        model.addAttribute("firstDayOffset",
                selectedMonth.atDay(1).getDayOfWeek().getValue() - 1);

        return "employee-attendance-calendar";
    }

    // Open Edit Attendance Form
    @GetMapping("/attendance/edit/{id}")
    public String showEditAttendanceForm(
            @PathVariable Long id,
            Model model) {
    	
    	model.addAttribute("activePage", "attendance");

        Attendance attendance = attendanceService.getAllAttendance()
                .stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Attendance record not found!"));

        model.addAttribute("attendance", attendance);

        return "edit-attendance";
    }

    // Update Attendance
    @PostMapping("/attendance/update")
    public String updateAttendance(
            @ModelAttribute("attendance") Attendance attendance,
            RedirectAttributes redirectAttributes) {

        attendanceService.updateAttendance(
                attendance.getId(), attendance);

        redirectAttributes.addFlashAttribute(
                "success", "Attendance updated successfully!");

        return "redirect:/attendance";
    }
    
    @GetMapping("/attendance/bulk")
    public String showBulkAttendancePage(Model model) {

        model.addAttribute("activePage", "attendance");
        model.addAttribute("defaultCheckInTime", defaultCheckInTime);

        model.addAttribute("defaultCheckOutTime", defaultCheckOutTime);

        // Fetch only active employees
        List<Employee> employees =
                employeeService.getActiveEmployees();

        model.addAttribute("employees", employees);

        // Get unique department names
        List<String> departments = employees.stream()
                .map(Employee::getDepartment)
                .filter(java.util.Objects::nonNull)
                .filter(dept -> !dept.isBlank())
                .distinct()
                .toList();

        model.addAttribute("departments", departments);

        // Default attendance date
        model.addAttribute("attendanceDate", LocalDate.now());

        return "bulk-attendance";
    }
    
    
    
    @PostMapping("/attendance/bulk")
    public String saveBulkAttendance(
            @ModelAttribute BulkAttendanceForm form,
            RedirectAttributes redirectAttributes) {

        try {
            List<Attendance> attendances = form.getAttendances()
                    .stream()
                    .map(dto -> {
                        Attendance attendance = new Attendance();

                        Employee employee = new Employee();
                        employee.setId(dto.getEmployeeId());

                        attendance.setEmployee(employee);
                        attendance.setAttendanceDate(form.getAttendanceDate());
                        attendance.setStatus(dto.getStatus());

                        if ("Absent".equalsIgnoreCase(dto.getStatus())
                                || "Leave".equalsIgnoreCase(dto.getStatus())) {
                            attendance.setCheckInTime(null);
                            attendance.setCheckOutTime(null);
                        } else {
                            attendance.setCheckInTime(dto.getCheckInTime());
                            attendance.setCheckOutTime(dto.getCheckOutTime());
                        }

                        return attendance;
                    })
                    .toList();

            BulkAttendanceResult result =
                    attendanceService.saveBulkAttendance(attendances);

            String message = result.savedCount()
                    + " attendance saved successfully, "
                    + result.skippedCount()
                    + " skipped (already marked).";

            redirectAttributes.addFlashAttribute("success", message);

        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }

        return "redirect:/attendance";
    }
    
    
    @Value("${attendance.default-check-in}")
    private LocalTime defaultCheckInTime;

    @Value("${attendance.default-check-out}")
    private LocalTime defaultCheckOutTime;
}
