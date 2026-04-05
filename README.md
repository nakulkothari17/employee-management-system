# Employee Management System

A production-style REST API built with Spring Boot as a portfolio project.

## Tech Stack
- Java 21
- Spring Boot 3.5
- Spring Data JPA (Hibernate)
- Spring Security (Basic Authentication)
- MySQL 8
- Lombok

## Features
- Full CRUD for 5 entities: Employee, Department, Address, Skill, Project
- Entity relationships: OneToOne, ManyToOne, ManyToMany
- Soft delete (records are never permanently removed)
- Global exception handling with meaningful error responses
- Search employees by name, department, and salary range using @Query
- Structured logging to console and file
- Basic Authentication securing all endpoints

## Entities & Relationships
- Employee → belongs to one Department (ManyToOne)
- Employee → has one Address (OneToOne)
- Employee → has many Skills (ManyToMany)
- Employee → works on many Projects (ManyToMany)

## API Endpoints

### Departments
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/departments | Get all departments |
| GET | /api/departments/{id} | Get department by id |
| POST | /api/departments | Create department |
| PUT | /api/departments/{id} | Update department |
| DELETE | /api/departments/{id} | Soft delete department |

### Employees
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/employees | Get all employees |
| GET | /api/employees/{id} | Get employee by id |
| POST | /api/employees/department/{id} | Create employee in department |
| PUT | /api/employees/{id} | Update employee |
| DELETE | /api/employees/{id} | Soft delete employee |
| GET | /api/employees/search/name?name= | Search by name |
| GET | /api/employees/search/department?deptName= | Search by department |
| GET | /api/employees/search/salary?min=&max= | Search by salary range |

### Addresses
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/addresses/employee/{employeeId} | Get address by employee |
| POST | /api/addresses | Create address |
| PUT | /api/addresses/employee/{employeeId} | Update address |
| DELETE | /api/addresses/employee/{employeeId} | Delete address |

### Skills
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/skills | Get all skills |
| GET | /api/skills/{id} | Get skill by id |
| POST | /api/skills | Create skill |
| PUT | /api/skills/{id} | Update skill |
| DELETE | /api/skills/{id} | Soft delete skill |

### Projects
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/projects | Get all projects |
| GET | /api/projects/{id} | Get project by id |
| POST | /api/projects | Create project |
| PUT | /api/projects/{id} | Update project |
| DELETE | /api/projects/{id} | Soft delete project |

## Authentication
All endpoints require Basic Authentication.
- User: `alice` / `pass123` (ROLE_USER)
- Admin: `admin` / `admin123` (ROLE_ADMIN)

## Running Locally
1. Install MySQL and create a database called `student_db`
2. Update `src/main/resources/application.properties` with your MySQL credentials
3. Run `DemoApplication.java`
4. Server starts on `http://localhost:9090/myapp`