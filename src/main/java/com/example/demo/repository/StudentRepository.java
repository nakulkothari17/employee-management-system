package com.example.demo.repository;

import com.example.demo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByName(String name);
    Optional<Student> findByEmail(String email);
    List<Student> findByAgeGreaterThan(int age);

    List<Student> findByDeletedFalse();
    List<Student> findByDeletedTrue();
}
