package com.example.demo.dto;

import java.time.LocalDate;
import java.util.List;

public class BulkAttendanceForm {

    private LocalDate attendanceDate;

    private List<BulkAttendanceDTO> attendances;

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(LocalDate attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public List<BulkAttendanceDTO> getAttendances() {
        return attendances;
    }

    public void setAttendances(List<BulkAttendanceDTO> attendances) {
        this.attendances = attendances;
    }
}
