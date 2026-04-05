package com.example.demo.service;

import com.example.demo.dto.DepartmentDTO;
import com.example.demo.entity.Department;
import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.DepartmentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    private DepartmentDTO toDTO(Department department) {
        DepartmentDTO dto = new DepartmentDTO();
        dto.setId(department.getId());
        dto.setName(department.getName());
        dto.setLocation(department.getLocation());
        return dto;
    }

    public List<DepartmentDTO> getAllDepartments() {
        log.info("Fetching all active departments");
        return departmentRepository.findAllActive()
                .stream().map(this::toDTO).toList();
    }

    public DepartmentDTO getById(Long id) {
        log.info("Fetching department with id: {}", id);
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Department not found with id: " + id));
        return toDTO(department);
    }

    public DepartmentDTO createDepartment(DepartmentDTO dto) {
        log.info("Creating department: {}", dto.getName());
        Department department = new Department();
        department.setName(dto.getName());
        department.setLocation(dto.getLocation());
        return toDTO(departmentRepository.save(department));
    }

    public DepartmentDTO updateDepartment(Long id, DepartmentDTO dto) {
        log.info("Updating department with id: {}", id);
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Department not found with id: " + id));
        department.setName(dto.getName());
        department.setLocation(dto.getLocation());
        return toDTO(departmentRepository.save(department));
    }

    public void softDelete(Long id) {
        log.warn("Soft deleting department with id: {}", id);
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Department not found with id: " + id));
        department.setDeleted(true);
        department.setDeletedAt(LocalDateTime.now());
        departmentRepository.save(department);
    }
}