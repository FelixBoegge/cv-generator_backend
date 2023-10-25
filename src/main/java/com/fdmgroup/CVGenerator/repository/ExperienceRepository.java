package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.Experience;

public interface ExperienceRepository extends JpaRepository<Experience, Integer> {

	Optional<Experience> findExperienceByCompanyName(String name);
	
}
