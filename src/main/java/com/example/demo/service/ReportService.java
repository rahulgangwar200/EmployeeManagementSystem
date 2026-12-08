package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.repository.EmpRepository;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.repository.AttendanceRepository;

import java.util.LinkedHashMap;
import java.util.Map;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import com.example.demo.entity.Employee;
@Service
public class ReportService {

    private final EmpRepository empRepository;
    private final DepartmentRepository departmentRepository;
    private final AttendanceRepository attendanceRepository;

    public ReportService(EmpRepository empRepository,
                         DepartmentRepository departmentRepository,
                         AttendanceRepository attendanceRepository) {

        this.empRepository = empRepository;
        this.departmentRepository = departmentRepository;
        this.attendanceRepository = attendanceRepository;
    }
    
    public long getTotalEmployees() {
        return empRepository.count();
    }
    
    
    public long getTotalDepartments() {
        return departmentRepository.count();
    }
    
    public long getTotalAttendanceRecords() {
        return attendanceRepository.count();
    }
    
    
    public long getActiveEmployees() {
        return empRepository.countByStatus("Active");
    }

    public long getInactiveEmployees() {
        return empRepository.countByStatus("Inactive");
    }
    
    
    
    public long getPresentCount() {
        return attendanceRepository.countByStatus("Present");
    }

    public long getAbsentCount() {
        return attendanceRepository.countByStatus("Absent");
    }

    public long getHalfDayCount() {
        return attendanceRepository.countByStatus("Half Day");
    }

    public long getLeaveCount() {
        return attendanceRepository.countByStatus("Leave");
    }
    
    
    public Map<String, Long> getDepartmentWiseEmployeeCount() {

        Map<String, Long> report = new LinkedHashMap<>();

        departmentRepository.findAll().forEach(department -> {
            String departmentName = department.getDepartmentName();

            long employeeCount =
                    empRepository.countByDepartment(departmentName);

            report.put(departmentName, employeeCount);
        });

        return report;
    }
    
    
    public Map<String, Long> getMonthlyAttendanceReport(YearMonth month) {

        Map<String, Long> report = new LinkedHashMap<>();

        LocalDate startDate = month.atDay(1);
        LocalDate endDate = month.atEndOfMonth();

        report.put("Present",
                attendanceRepository.countByAttendanceDateBetweenAndStatus(
                        startDate, endDate, "Present"));

        report.put("Absent",
                attendanceRepository.countByAttendanceDateBetweenAndStatus(
                        startDate, endDate, "Absent"));

        report.put("Half Day",
                attendanceRepository.countByAttendanceDateBetweenAndStatus(
                        startDate, endDate, "Half Day"));

        report.put("Leave",
                attendanceRepository.countByAttendanceDateBetweenAndStatus(
                        startDate, endDate, "Leave"));

        return report;
    }
    
 // Today's Present Employees
    public long getTodayPresentCount() {
        LocalDate today = LocalDate.now();

        return attendanceRepository
                .countByAttendanceDateBetweenAndStatus(today, today, "Present");
    }

    // Today's Absent Employees
    public long getTodayAbsentCount() {
        LocalDate today = LocalDate.now();

        return attendanceRepository
                .countByAttendanceDateBetweenAndStatus(today, today, "Absent");
    }

    // Today's Total Attendance Records
    public long getTodayAttendanceCount() {
        LocalDate today = LocalDate.now();

        return attendanceRepository.countByAttendanceDateBetweenAndStatus(
                today, today, "Present")
                + attendanceRepository.countByAttendanceDateBetweenAndStatus(
                today, today, "Absent")
                + attendanceRepository.countByAttendanceDateBetweenAndStatus(
                today, today, "Half Day")
                + attendanceRepository.countByAttendanceDateBetweenAndStatus(
                today, today, "Leave");
    }

    // Today's Attendance Percentage
    public double getTodayAttendancePercentage() {
        long total = getTodayAttendanceCount();

        if (total == 0) {
            return 0.0;
        }

        return (getTodayPresentCount() * 100.0) / total;
    }
    
    public List<Employee> getRecentEmployees() {
        return empRepository.findTop5ByOrderByIdDesc();
    }
}
