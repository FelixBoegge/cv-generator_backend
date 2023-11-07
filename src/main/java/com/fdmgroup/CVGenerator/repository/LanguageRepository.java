package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.Language;

public interface LanguageRepository extends JpaRepository<Language, Integer>{
	
	Optional<Language> findLanguageByLanguageType (String languageType);
	
}
