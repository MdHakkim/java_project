package com.hakkim.employeeapi.controller;

import com.hakkim.employeeapi.dto.ApiResponse;
import com.hakkim.employeeapi.dto.EmployeeRequest;
import com.hakkim.employeeapi.dto.EmployeeResponse;
import com.hakkim.employeeapi.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Employee REST Controller
 * = app/Http/Controllers/EmployeeController.php in Laravel
 *
 * Base URL: /api/employees
 */
@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    /**
     * GET /api/employees
     * GET /api/employees?page=0&size=10&sortBy=firstName
     * GET /api/employees?search=john
     * GET /api/employees?departmentId=1
     */
    @GetMapping
    public ResponseEntity<ApiResponse<Page<EmployeeResponse>>> getAll(
            @RequestParam(defaultValue = "0")    int page,
            @RequestParam(defaultValue = "10")   int size,
            @RequestParam(defaultValue = "id")   String sortBy,
            @RequestParam(required = false)      String search,
            @RequestParam(required = false)      Long departmentId) {

        Page<EmployeeResponse> result;

        if (search != null && !search.isBlank()) {
            result = service.search(search, page, size);
        } else if (departmentId != null) {
            result = service.getByDepartment(departmentId, page, size);
        } else {
            result = service.getAll(page, size, sortBy);
        }

        return ResponseEntity.ok(ApiResponse.success(
                "Employees fetched successfully", result));
    }

    /**
     * GET /api/employees/1
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success(service.getById(id)));
    }

    /**
     * POST /api/employees
     */
    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponse>> create(
            @Valid @RequestBody EmployeeRequest request) {
        EmployeeResponse created = service.create(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Employee created successfully", created));
    }

    /**
     * PUT /api/employees/1
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success("Employee updated successfully",
                        service.update(id, request)));
    }

    /**
     * DELETE /api/employees/1
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(
                ApiResponse.success("Employee deleted successfully", null));
    }

    /**
     * PATCH /api/employees/1/status?status=INACTIVE
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<EmployeeResponse>> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return ResponseEntity.ok(
                ApiResponse.success("Status updated",
                        service.updateStatus(id, status)));
    }
}
