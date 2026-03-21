package com.hakkim.employeeapi.dto;

import com.hakkim.employeeapi.entity.Employee;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class EmployeeResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String fullName;
    private String email;
    private String phone;
    private String jobTitle;
    private BigDecimal salary;
    private LocalDate joiningDate;
    private String status;
    private String departmentName;
    private Long departmentId;
    private LocalDateTime createdAt;

    // Convert Entity → DTO
    public static EmployeeResponse fromEntity(Employee e) {
        EmployeeResponse dto = new EmployeeResponse();
        dto.setId(e.getId());
        dto.setFirstName(e.getFirstName());
        dto.setLastName(e.getLastName());
        dto.setFullName(e.getFirstName() + " " + e.getLastName());
        dto.setEmail(e.getEmail());
        dto.setPhone(e.getPhone());
        dto.setJobTitle(e.getJobTitle());
        dto.setSalary(e.getSalary());
        dto.setJoiningDate(e.getJoiningDate());
        dto.setStatus(e.getStatus().name());
        dto.setDepartmentId(e.getDepartment().getId());
        dto.setDepartmentName(e.getDepartment().getName());
        dto.setCreatedAt(e.getCreatedAt());
        return dto;
    }
}
