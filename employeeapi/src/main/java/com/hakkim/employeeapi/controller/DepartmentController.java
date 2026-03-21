package com.hakkim.employeeapi.controller;

import com.hakkim.employeeapi.dto.ApiResponse;
import com.hakkim.employeeapi.dto.DepartmentRequest;
import com.hakkim.employeeapi.entity.Department;
import com.hakkim.employeeapi.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/departments")
@CrossOrigin(origins = "*")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    // GET /api/departments
    @GetMapping
    public ResponseEntity<ApiResponse<List<Department>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.success("Departments fetched", service.getAll()));
    }

    // GET /api/departments/1
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Department>> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    // GET /api/departments/1/summary
    @GetMapping("/{id}/summary")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getSummary(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success("Department summary", service.getSummary(id)));
    }

    // POST /api/departments
    @PostMapping
    public ResponseEntity<ApiResponse<Department>> create(
            @Valid @RequestBody DepartmentRequest request) {
        Department created = service.create(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Department created", created));
    }

    // PUT /api/departments/1
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Department>> update(
            @PathVariable Long id,
            @Valid @RequestBody DepartmentRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success("Department updated", service.update(id, request)));
    }

    // DELETE /api/departments/1
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(
                ApiResponse.success("Department deleted", null));
    }
}
