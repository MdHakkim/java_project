package com.hakkim.employeeapi.repository;

import com.hakkim.employeeapi.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Find by email — = User::where('email', $email)->first()
    Optional<Employee> findByEmail(String email);

    // Find by department — = User::where('department_id', $id)->get()
    List<Employee> findByDepartmentId(Long departmentId);

    // Find active employees only
    List<Employee> findByStatus(Employee.EmployeeStatus status);

    // Check if email already exists (for validation)
    boolean existsByEmail(String email);

    // Search by name or email — like Laravel LIKE query
    @Query("SELECT e FROM Employee e WHERE " +
           "LOWER(e.firstName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(e.lastName)  LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(e.email)     LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(e.jobTitle)  LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Employee> searchEmployees(@Param("search") String search, Pageable pageable);

    // Get employees by department with pagination
    Page<Employee> findByDepartmentId(Long departmentId, Pageable pageable);

    // Count employees per department
    long countByDepartmentId(Long departmentId);
}
