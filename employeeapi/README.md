# Employee Management REST API 🚀

A **production-ready REST API** built with Spring Boot, JPA, and MySQL.  
Features full CRUD operations, input validation, global exception handling, pagination, and search.

---

## Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| Java | 17 | Programming language |
| Spring Boot | 3.2.x | Application framework |
| Spring Data JPA | 3.2.x | ORM / Database layer |
| Hibernate | 6.x | JPA implementation |
| MySQL | 8.x | Relational database |
| Lombok | Latest | Boilerplate reduction |
| Maven | 3.x | Dependency management |

---

## Features

- ✅ Full CRUD for **Employees** and **Departments**
- ✅ Input validation with meaningful error messages
- ✅ Global exception handling — clean JSON error responses
- ✅ Pagination and sorting on all list endpoints
- ✅ Search employees by name, email, or job title
- ✅ Filter employees by department
- ✅ Update employee status (Active, Inactive, On Leave)
- ✅ DTO pattern — clean separation of API and database layers
- ✅ Layered architecture: Controller → Service → Repository

---

## Project Structure

```
src/main/java/com/hakkim/employeeapi/
├── controller/
│   ├── EmployeeController.java      # REST endpoints for employees
│   └── DepartmentController.java    # REST endpoints for departments
├── service/
│   ├── EmployeeService.java         # Business logic
│   └── DepartmentService.java       # Business logic
├── repository/
│   ├── EmployeeRepository.java      # Database queries
│   └── DepartmentRepository.java    # Database queries
├── entity/
│   ├── Employee.java                # Employee DB model
│   └── Department.java              # Department DB model
├── dto/
│   ├── EmployeeRequest.java         # Input DTO with validation
│   ├── EmployeeResponse.java        # Output DTO
│   ├── DepartmentRequest.java       # Department input DTO
│   └── ApiResponse.java             # Standard response wrapper
├── exception/
│   ├── ResourceNotFoundException.java
│   └── GlobalExceptionHandler.java  # Catches all exceptions
└── EmployeeApiApplication.java      # Main entry point
```

---

## Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+
- MySQL 8+
- IntelliJ IDEA (recommended)

### 1. Clone the repository
```bash
git clone https://github.com/YOUR_USERNAME/employee-api.git
cd employee-api
```

### 2. Create the MySQL database
```sql
CREATE DATABASE employee_db;
```

### 3. Update database config
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 4. Run the application
```bash
mvn spring-boot:run
```

The server starts at: **http://localhost:8080**

---

## API Endpoints

### Departments

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/departments` | Get all departments |
| GET | `/api/departments/{id}` | Get department by ID |
| GET | `/api/departments/{id}/summary` | Get department + employee count |
| POST | `/api/departments` | Create department |
| PUT | `/api/departments/{id}` | Update department |
| DELETE | `/api/departments/{id}` | Delete department |

### Employees

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/employees` | Get all employees (paginated) |
| GET | `/api/employees?search=john` | Search employees |
| GET | `/api/employees?departmentId=1` | Filter by department |
| GET | `/api/employees?page=0&size=5&sortBy=firstName` | Pagination + sort |
| GET | `/api/employees/{id}` | Get employee by ID |
| POST | `/api/employees` | Create employee |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |
| PATCH | `/api/employees/{id}/status?status=INACTIVE` | Update status |

---

## Sample API Requests

### Create a Department
```bash
curl -X POST http://localhost:8080/api/departments \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Engineering",
    "description": "Software development team",
    "location": "Dubai, UAE"
  }'
```

### Create an Employee
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Mohamed",
    "lastName": "Hakkim",
    "email": "hakkim@company.com",
    "phone": "+971501234567",
    "jobTitle": "Senior Software Engineer",
    "salary": 15000.00,
    "joiningDate": "2024-01-15",
    "departmentId": 1
  }'
```

### Response Format
```json
{
  "success": true,
  "message": "Employee created successfully",
  "timestamp": "2026-03-21T10:00:00",
  "data": {
    "id": 1,
    "fullName": "Mohamed Hakkim",
    "email": "hakkim@company.com",
    "jobTitle": "Senior Software Engineer",
    "salary": 15000.00,
    "departmentName": "Engineering",
    "status": "ACTIVE"
  }
}
```

### Validation Error Response
```json
{
  "success": false,
  "message": "Validation failed",
  "errors": {
    "email": "Please provide a valid email address",
    "salary": "Salary must be greater than 0"
  }
}
```

---

## Author

**Mohamed Hakkim**  
Senior Software Engineer | Java & Full Stack Developer  
📍 Dubai, UAE  
🔗 [LinkedIn](https://www.linkedin.com/in/mohamed-hakkim-4aa09b89/)

---

## License

MIT License — free to use and modify.
