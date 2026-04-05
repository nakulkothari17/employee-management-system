package com.example.demo.repository;

import com.example.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Only active (non-deleted) employees
    @Query("SELECT e FROM Employee e WHERE e.deleted = false")
    List<Employee> findAllActive();

    // Find active employee by id
    @Query("SELECT e FROM Employee e WHERE e.id = :id AND e.deleted = false")
    Optional<Employee> findActiveById(@Param("id") Long id);

    // Search by name (Step 4 - adding now so it's ready)
    @Query("SELECT e FROM Employee e WHERE e.deleted = false AND LOWER(e.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Employee> searchByName(@Param("name") String name);

    // Search by department name (Step 4)
    @Query("SELECT e FROM Employee e WHERE e.deleted = false AND LOWER(e.department.name) LIKE LOWER(CONCAT('%', :deptName, '%'))")
    List<Employee> searchByDepartment(@Param("deptName") String deptName);

    // Search by salary range (Step 4)
    @Query("SELECT e FROM Employee e WHERE e.deleted = false AND e.salary BETWEEN :min AND :max")
    List<Employee> findBySalaryRange(@Param("min") Double min, @Param("max") Double max);
}