package com.example.demo.repository;

import com.example.demo.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {

    // Only return skills that are NOT soft deleted
    @Query("SELECT s FROM Skill s WHERE s.deleted = false")
    List<Skill> findAllActive();
}