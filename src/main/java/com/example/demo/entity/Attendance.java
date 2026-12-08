package com.example.demo.entity;

import java.time.LocalDate;
import com.example.demo.entity.Employee;
import java.time.LocalTime;

import jakarta.persistence.*;

@Entity
@Table(name = "attendance")
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate attendanceDate;

    private LocalTime checkInTime;

    private LocalTime checkOutTime;

    private String status;
    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    public Attendance() {
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getAttendanceDate() {
		return attendanceDate;
	}

	public void setAttendanceDate(LocalDate attendanceDate) {
		this.attendanceDate = attendanceDate;
	}

	public LocalTime getCheckInTime() {
		return checkInTime;
	}

	public void setCheckInTime(LocalTime checkInTime) {
		this.checkInTime = checkInTime;
	}

	public LocalTime getCheckOutTime() {
		return checkOutTime;
	}

	public void setCheckOutTime(LocalTime checkOutTime) {
		this.checkOutTime = checkOutTime;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	public Employee getEmployee() {
	    return employee;
	}

	public void setEmployee(Employee employee) {
	    this.employee = employee;
	}
	
	

	@Override
	public String toString() {
		return "Attendance [id=" + id + ", attendanceDate=" + attendanceDate + ", checkInTime=" + checkInTime
				+ ", checkOutTime=" + checkOutTime + ", status=" + status + "]";
	}

	public Attendance(Long id, LocalDate attendanceDate,
	        LocalTime checkInTime, LocalTime checkOutTime,
	        String status, Employee employee) {

	    this.id = id;
	    this.attendanceDate = attendanceDate;
	    this.checkInTime = checkInTime;
	    this.checkOutTime = checkOutTime;
	    this.status = status;
	    this.employee = employee;
	}
    
    

}