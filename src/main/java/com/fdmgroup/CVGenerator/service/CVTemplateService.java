package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.CVTemplate;
import com.fdmgroup.CVGenerator.repository.CVTemplateRepository;

/**
 * Service class for managing CV templates.
 * Handles operations like retrieving, adding, updating, and deleting CV templates.
 *
 */
@Service
public class CVTemplateService {
	
	@Autowired
	private CVTemplateRepository repo;

	public CVTemplateService(CVTemplateRepository repo) {
		this.repo = repo;
	}

	public List<CVTemplate> getAllCVTemplate() {
		List<CVTemplate> allCVTemplates = repo.findAll();
		return allCVTemplates;
	}

	public CVTemplate getCVTemplateById(int id) {
		Optional<CVTemplate> optCVTemplate = repo.findById(id);
		if (optCVTemplate.isEmpty()) {
			throw new ResourceNotFoundException("CVTemplate with id '" + id + "' not found");
		}
		return optCVTemplate.get();
	}

	public CVTemplate getCVTemplateByFirstNameAndLastName(String firstName, String lastName) {
		Optional<CVTemplate> optCVTemplate = repo.findByFirstNameAndLastName(firstName, lastName);
		if (optCVTemplate.isEmpty()) {
			throw new ResourceNotFoundException("CVTemplate with first name '" + firstName + "' and last name '" + lastName + "' not found");
		}
		return optCVTemplate.get();
	}

	public CVTemplate addCVTemplate(CVTemplate CVTemplate) {
		return repo.save(CVTemplate);
	}

	public CVTemplate updateCVTemplate(CVTemplate CVTemplate, int id) {
		Optional<CVTemplate> optCVTemplate = repo.findById(id);
		if (optCVTemplate.isEmpty()) {
			throw new ResourceNotFoundException("CVTemplate with id '" + id + "' not found");
		}
		CVTemplate.setId(id);
		return repo.save(CVTemplate);
	}

	public void deleteCVTemplate(int id) {
		Optional<CVTemplate> optCVTemplate = repo.findById(id);
		if (optCVTemplate.isEmpty()) {
			throw new ResourceNotFoundException("CVTemplate with id '" + id + "' not found");
		}
		repo.deleteById(id);
	}

}
