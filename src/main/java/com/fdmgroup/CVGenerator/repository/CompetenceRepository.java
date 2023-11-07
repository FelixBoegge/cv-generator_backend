package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.Competence;

public interface CompetenceRepository extends JpaRepository<Competence, Integer>{
	
	Optional<Competence> findCompetenceByCompetenceName (String competenceName);
	
}
