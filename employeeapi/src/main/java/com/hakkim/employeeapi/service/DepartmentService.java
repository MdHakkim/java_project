package com.hakkim.employeeapi.service;

import com.hakkim.employeeapi.dto.DepartmentRequest;
import com.hakkim.employeeapi.entity.Department;
import com.hakkim.employeeapi.exception.ResourceNotFoundException;
import com.hakkim.employeeapi.repository.DepartmentRepository;
import com.hakkim.employeeapi.repository.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class DepartmentService {

    private final DepartmentRepository departmentRepo;
    private final EmployeeRepository employeeRepo;

    public DepartmentService(DepartmentRepository departmentRepo,
                             EmployeeRepository employeeRepo) {
        this.departmentRepo = departmentRepo;
        this.employeeRepo = employeeRepo;
    }

    public List<Department> getAll() {
        return departmentRepo.findAll();
    }

    public Department getById(Long id) {
        return departmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department", id));
    }

    @Transactional
    public Department create(DepartmentRequest request) {
        log.info("Creating department: {}", request.getName());
        Department dept = new Department();
        dept.setName(request.getName());
        dept.setDescription(request.getDescription());
        dept.setLocation(request.getLocation());
        return departmentRepo.save(dept);
    }

    @Transactional
    public Department update(Long id, DepartmentRequest request) {
        Department dept = getById(id);
        dept.setName(request.getName());
        dept.setDescription(request.getDescription());
        dept.setLocation(request.getLocation());
        return departmentRepo.save(dept);
    }

    @Transactional
    public void delete(Long id) {
        Department dept = getById(id);
        long empCount = employeeRepo.countByDepartmentId(id);
        if (empCount > 0) {
            throw new RuntimeException(
                "Cannot delete department — it has " + empCount + " employee(s). Reassign them first.");
        }
        departmentRepo.delete(dept);
    }

    // Summary: department + employee count
    public Map<String, Object> getSummary(Long id) {
        Department dept = getById(id);
        long count = employeeRepo.countByDepartmentId(id);
        Map<String, Object> summary = new HashMap<>();
        summary.put("department", dept);
        summary.put("employeeCount", count);
        return summary;
    }
}
