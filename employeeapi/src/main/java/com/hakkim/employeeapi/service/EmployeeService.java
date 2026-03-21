package com.hakkim.employeeapi.service;

import com.hakkim.employeeapi.dto.EmployeeRequest;
import com.hakkim.employeeapi.dto.EmployeeResponse;
import com.hakkim.employeeapi.entity.Department;
import com.hakkim.employeeapi.entity.Employee;
import com.hakkim.employeeapi.exception.ResourceNotFoundException;
import com.hakkim.employeeapi.repository.DepartmentRepository;
import com.hakkim.employeeapi.repository.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Employee Service — all business logic lives here
 * = App/Services/EmployeeService.php in Laravel
 */
@Service
@Slf4j
public class EmployeeService {

    private final EmployeeRepository employeeRepo;
    private final DepartmentRepository departmentRepo;

    // Constructor injection — Spring injects these automatically
    public EmployeeService(EmployeeRepository employeeRepo,
                           DepartmentRepository departmentRepo) {
        this.employeeRepo = employeeRepo;
        this.departmentRepo = departmentRepo;
    }

    // GET ALL — with pagination and sorting
    // = Employee::paginate(10) in Laravel
    public Page<EmployeeResponse> getAll(int page, int size, String sortBy) {
        log.info("Fetching all employees — page: {}, size: {}", page, size);
        PageRequest pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return employeeRepo.findAll(pageable)
                .map(EmployeeResponse::fromEntity);
    }

    // GET BY ID
    // = Employee::findOrFail($id) in Laravel
    public EmployeeResponse getById(Long id) {
        log.info("Fetching employee with ID: {}", id);
        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", id));
        return EmployeeResponse.fromEntity(employee);
    }

    // CREATE
    // = Employee::create($data) in Laravel
    @Transactional
    public EmployeeResponse create(EmployeeRequest request) {
        log.info("Creating employee: {}", request.getEmail());

        // Check department exists
        Department department = departmentRepo.findById(request.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department", request.getDepartmentId()));

        // Build employee entity from request DTO
        Employee employee = new Employee();
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setPhone(request.getPhone());
        employee.setJobTitle(request.getJobTitle());
        employee.setSalary(request.getSalary());
        employee.setJoiningDate(request.getJoiningDate());
        employee.setDepartment(department);
        employee.setStatus(Employee.EmployeeStatus.ACTIVE);

        Employee saved = employeeRepo.save(employee);
        log.info("Employee created with ID: {}", saved.getId());
        return EmployeeResponse.fromEntity(saved);
    }

    // UPDATE
    // = $employee->update($data) in Laravel
    @Transactional
    public EmployeeResponse update(Long id, EmployeeRequest request) {
        log.info("Updating employee ID: {}", id);

        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", id));

        Department department = departmentRepo.findById(request.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department", request.getDepartmentId()));

        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setPhone(request.getPhone());
        employee.setJobTitle(request.getJobTitle());
        employee.setSalary(request.getSalary());
        employee.setJoiningDate(request.getJoiningDate());
        employee.setDepartment(department);

        return EmployeeResponse.fromEntity(employeeRepo.save(employee));
    }

    // DELETE
    // = $employee->delete() in Laravel
    @Transactional
    public void delete(Long id) {
        log.info("Deleting employee ID: {}", id);
        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", id));
        employeeRepo.delete(employee);
        log.info("Employee deleted: {}", id);
    }

    // SEARCH — by name, email, job title
    public Page<EmployeeResponse> search(String keyword, int page, int size) {
        log.info("Searching employees with keyword: {}", keyword);
        PageRequest pageable = PageRequest.of(page, size, Sort.by("firstName"));
        return employeeRepo.searchEmployees(keyword, pageable)
                .map(EmployeeResponse::fromEntity);
    }

    // GET BY DEPARTMENT
    public Page<EmployeeResponse> getByDepartment(Long departmentId, int page, int size) {
        // Check department exists first
        departmentRepo.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department", departmentId));

        PageRequest pageable = PageRequest.of(page, size, Sort.by("firstName"));
        return employeeRepo.findByDepartmentId(departmentId, pageable)
                .map(EmployeeResponse::fromEntity);
    }

    // UPDATE STATUS (Active, Inactive, On Leave)
    @Transactional
    public EmployeeResponse updateStatus(Long id, String status) {
        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", id));
        employee.setStatus(Employee.EmployeeStatus.valueOf(status.toUpperCase()));
        return EmployeeResponse.fromEntity(employeeRepo.save(employee));
    }
}
