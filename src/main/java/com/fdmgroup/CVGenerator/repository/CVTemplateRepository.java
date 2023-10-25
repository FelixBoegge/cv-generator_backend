package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.CVTemplate;

public interface CVTemplateRepository extends JpaRepository<CVTemplate, Integer> {
	
	Optional<CVTemplate> findByFirstNameAndLastName(String firstName, String lastName);

}
