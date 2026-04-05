package com.example.demo.controller;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAll() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getById(id));
    }

    @PostMapping("/department/{departmentId}")
    public ResponseEntity<EmployeeDTO> create(@PathVariable Long departmentId,
                                               @RequestBody EmployeeDTO dto) {
        return ResponseEntity.ok(employeeService.createEmployee(departmentId, dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDTO> update(@PathVariable Long id,
                                               @RequestBody EmployeeDTO dto) {
        return ResponseEntity.ok(employeeService.updateEmployee(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        employeeService.softDelete(id);
        return ResponseEntity.ok("Employee soft deleted successfully");
    }

    @GetMapping("/search/name")
    public ResponseEntity<List<EmployeeDTO>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(employeeService.searchByName(name));
    }

    @GetMapping("/search/department")
    public ResponseEntity<List<EmployeeDTO>> searchByDept(@RequestParam String deptName) {
        return ResponseEntity.ok(employeeService.searchByDepartment(deptName));
    }

    @GetMapping("/search/salary")
    public ResponseEntity<List<EmployeeDTO>> searchBySalary(@RequestParam Double min,
                                                              @RequestParam Double max) {
        return ResponseEntity.ok(employeeService.findBySalaryRange(min, max));
    }
}