package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.Education;


public interface EducationRepository extends JpaRepository<Education, Integer> {

	Optional<Education> findEducationByUniversityName (String name);

}
