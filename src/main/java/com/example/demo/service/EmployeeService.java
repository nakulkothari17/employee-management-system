package com.example.demo.service;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.entity.Department;
import com.example.demo.entity.Employee;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.repository.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public EmployeeDTO convertToDTO(Employee employee) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setPosition(employee.getPosition());
        dto.setSalary(employee.getSalary());
        if (employee.getDepartment() != null) {
            dto.setDepartmentName(employee.getDepartment().getName());
        }
        return dto;
    }

    public List<EmployeeDTO> getAllEmployees() {
        log.info("Fetching all active employees");
        return employeeRepository.findAllActive()
                .stream().map(this::convertToDTO).toList();
    }

    public EmployeeDTO getById(Long id) {
        log.info("Fetching employee with id: {}", id);
        Employee employee = employeeRepository.findActiveById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Employee not found with id: " + id));
        return convertToDTO(employee);
    }

    public EmployeeDTO createEmployee(Long departmentId, EmployeeDTO dto) {
        log.info("Creating employee: {}", dto.getName());
        Department dept = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Department not found with id: " + departmentId));
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setPosition(dto.getPosition());
        employee.setSalary(dto.getSalary());
        employee.setDepartment(dept);
        return convertToDTO(employeeRepository.save(employee));
    }

    public EmployeeDTO updateEmployee(Long id, EmployeeDTO dto) {
        log.info("Updating employee with id: {}", id);
        Employee employee = employeeRepository.findActiveById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Employee not found with id: " + id));
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setPosition(dto.getPosition());
        employee.setSalary(dto.getSalary());
        return convertToDTO(employeeRepository.save(employee));
    }

    public void softDelete(Long id) {
        log.warn("Soft deleting employee with id: {}", id);
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Employee not found with id: " + id));
        employee.setDeleted(true);
        employee.setDeletedAt(LocalDateTime.now());
        employeeRepository.save(employee);
    }

    public List<EmployeeDTO> searchByName(String name) {
        log.info("Searching employees by name: {}", name);
        return employeeRepository.searchByName(name)
                .stream().map(this::convertToDTO).toList();
    }

    public List<EmployeeDTO> searchByDepartment(String deptName) {
        log.info("Searching employees by department: {}", deptName);
        return employeeRepository.searchByDepartment(deptName)
                .stream().map(this::convertToDTO).toList();
    }

    public List<EmployeeDTO> findBySalaryRange(Double min, Double max) {
        log.info("Searching employees by salary range: {} - {}", min, max);
        return employeeRepository.findBySalaryRange(min, max)
                .stream().map(this::convertToDTO).toList();
    }
}