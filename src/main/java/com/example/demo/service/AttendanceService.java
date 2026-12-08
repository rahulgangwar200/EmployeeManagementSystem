
package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.BulkAttendanceResult;
import com.example.demo.entity.Attendance;
import com.example.demo.entity.Employee;
import com.example.demo.repository.AttendanceRepository;
import com.example.demo.repository.EmpRepository;

import jakarta.transaction.Transactional;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    private final EmpRepository employeeRepository;

    public AttendanceService(
            AttendanceRepository attendanceRepository,
            EmpRepository employeeRepository) {

        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
    }

    // Get all attendance records
    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    // Get attendance by date
    public List<Attendance> getAttendanceByDate(LocalDate date) {
        return attendanceRepository.findByAttendanceDate(date);
    }

    // Get employee attendance history
    public List<Attendance> getAttendanceByEmployee(Long employeeId) {
        return attendanceRepository.findByEmployeeId(employeeId);
    }

    // Mark new attendance
    public Attendance markAttendance(Attendance attendance) {

        Long employeeId = attendance.getEmployee().getId();

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found!"));

        boolean alreadyMarked = attendanceRepository
                .findByEmployeeIdAndAttendanceDate(
                        employeeId,
                        attendance.getAttendanceDate())
                .isPresent();

        if (alreadyMarked) {
            throw new RuntimeException(
                    "Attendance already marked for this employee!");
        }

        attendance.setEmployee(employee);

        return attendanceRepository.save(attendance);
    }

    // Update existing attendance
    public Attendance updateAttendance(Long id, Attendance updatedAttendance) {

        Attendance existingAttendance = attendanceRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Attendance record not found!"));

        Long employeeId = existingAttendance.getEmployee().getId();

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found!"));

        existingAttendance.setAttendanceDate(
                updatedAttendance.getAttendanceDate());

        existingAttendance.setCheckInTime(
                updatedAttendance.getCheckInTime());

        existingAttendance.setCheckOutTime(
                updatedAttendance.getCheckOutTime());

        existingAttendance.setStatus(
                updatedAttendance.getStatus());

        existingAttendance.setEmployee(employee);

        return attendanceRepository.save(existingAttendance);
    }
    

    // Search attendance by employee name
    public List<Attendance> searchAttendanceByEmployeeName(String keyword) {

        String searchKeyword = keyword.trim().toLowerCase();

        return attendanceRepository.findAll().stream()
                .filter(attendance -> {

                    Employee employee = attendance.getEmployee();

                    String firstName = employee.getFirstName().toLowerCase();
                    String lastName = employee.getLastName().toLowerCase();

                    String fullName = firstName + " " + lastName;

                    return firstName.contains(searchKeyword)
                            || lastName.contains(searchKeyword)
                            || fullName.contains(searchKeyword);
                })
                .toList();
    }
    
    @Transactional

    public BulkAttendanceResult saveBulkAttendance(
            List<Attendance> attendances) {

        int savedCount = 0;
        int skippedCount = 0;

        for (Attendance attendance : attendances) {

            Long employeeId = attendance.getEmployee().getId();

            Employee employee = employeeRepository.findById(employeeId)
                    .orElseThrow(() ->
                            new RuntimeException("Employee not found!"));

            boolean alreadyMarked = attendanceRepository
                    .findByEmployeeIdAndAttendanceDate(
                            employeeId,
                            attendance.getAttendanceDate())
                    .isPresent();

            if (alreadyMarked) {
                skippedCount++;
                continue;
            }

            attendance.setEmployee(employee);

            attendanceRepository.save(attendance);
            savedCount++;
        }

        return new BulkAttendanceResult(savedCount, skippedCount);
    }

}
