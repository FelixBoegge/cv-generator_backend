package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.SkillSet;

public interface SkillSetRepository extends JpaRepository<SkillSet, Integer> {
	
	Optional<SkillSet> findBySkillCategory(String category);

}
