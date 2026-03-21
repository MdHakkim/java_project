package com.hakkim.employeeapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Employee Management REST API
 * Author: Mohamed Hakkim
 * GitHub: github.com/hakkim
 *
 * Features:
 *  - Full CRUD for Employees and Departments
 *  - Input validation with meaningful error messages
 *  - Global exception handling
 *  - Pagination and sorting
 *  - Search by name, email, department
 */
@SpringBootApplication
public class EmployeeApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeeApiApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("  Employee API is running!");
        System.out.println("  URL: http://localhost:8080/api");
        System.out.println("  Employees: http://localhost:8080/api/employees");
        System.out.println("  Departments: http://localhost:8080/api/departments");
        System.out.println("========================================\n");
    }
}
