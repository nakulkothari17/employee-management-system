package com.example.demo.service;

import com.example.demo.dto.SkillDTO;
import com.example.demo.entity.Skill;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.SkillRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class SkillService {

    @Autowired
    private SkillRepository skillRepository;

    private SkillDTO toDTO(Skill skill) {
        SkillDTO dto = new SkillDTO();
        dto.setId(skill.getId());
        dto.setName(skill.getName());
        dto.setCategory(skill.getCategory());
        return dto;
    }

    public List<SkillDTO> getAllSkills() {
        log.info("Fetching all active skills");
        return skillRepository.findAllActive()
                .stream().map(this::toDTO).toList();
    }

    public SkillDTO getById(Long id) {
        log.info("Fetching skill with id: {}", id);
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill not found with id: " + id));
        return toDTO(skill);
    }

    public SkillDTO createSkill(SkillDTO dto) {
        log.info("Creating skill: {}", dto.getName());
        Skill skill = new Skill();
        skill.setName(dto.getName());
        skill.setCategory(dto.getCategory());
        return toDTO(skillRepository.save(skill));
    }

    public SkillDTO updateSkill(Long id, SkillDTO dto) {
        log.info("Updating skill with id: {}", id);
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill not found with id: " + id));
        skill.setName(dto.getName());
        skill.setCategory(dto.getCategory());
        return toDTO(skillRepository.save(skill));
    }

    public void softDelete(Long id) {
        log.warn("Soft deleting skill with id: {}", id);
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill not found with id: " + id));
        skill.setDeleted(true);
        skill.setDeletedAt(LocalDateTime.now());
        skillRepository.save(skill);
    }
}