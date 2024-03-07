package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.CVTemplate;
import com.fdmgroup.CVGenerator.model.Location;
import com.fdmgroup.CVGenerator.model.Stream;
import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.repository.CVTemplateRepository;
import com.fdmgroup.CVGenerator.repository.LocationRepository;
import com.fdmgroup.CVGenerator.repository.StreamRepository;
import com.fdmgroup.CVGenerator.repository.UserRepository;

import lombok.RequiredArgsConstructor;

/**
 * Service class for managing CV templates.
 * Handles operations like retrieving, adding, updating, and deleting CV templates.
 *
 */
@Service
@RequiredArgsConstructor
public class CVTemplateService {
	
	private final CVTemplateRepository cvTemplateRepo;
	private final UserRepository userRepo;
	private final LocationRepository locationRepo;
	private final StreamRepository streamRepo;


	public List<CVTemplate> getAllCVTemplate() {
		List<CVTemplate> allCVTemplates = cvTemplateRepo.findAll();
		return allCVTemplates;
	}

	public CVTemplate getCVTemplateById(int id) {
		Optional<CVTemplate> optCVTemplate = cvTemplateRepo.findById(id);
		if (optCVTemplate.isEmpty()) {
			throw new ResourceNotFoundException("CVTemplate with id '" + id + "' not found");
		}
		return optCVTemplate.get();
	}
	
	public List<CVTemplate> getCVTemplateByUser(String email) {
		Optional<User> optUser = userRepo.findByEmail(email);
		if (optUser.isEmpty()) {
			throw new ResourceNotFoundException("User with email '" + email + "' not found");
		}
		List<CVTemplate> cvTemplatesByUser = cvTemplateRepo.findByUser(optUser.get());
		return cvTemplatesByUser;
	}

//	public CVTemplate getCVTemplateByFirstNameAndLastName(String firstName, String lastName) {
//		Optional<CVTemplate> optCVTemplate = cvTemplateRepo.findByFirstNameAndLastName(firstName, lastName);
//		if (optCVTemplate.isEmpty()) {
//			throw new ResourceNotFoundException("CVTemplate with first name '" + firstName + "' and last name '" + lastName + "' not found");
//		}
//		return optCVTemplate.get();
//	}
	
	public Optional<CVTemplate> getCVTemplateByLocationAndStream(String locationName, String streamName) {
		Optional<Location> optLocation = locationRepo.findByLocationName(locationName);
		Optional<Stream> optStream = streamRepo.findByStreamName(streamName);
		if (optLocation.isEmpty()) {
			throw new ResourceNotFoundException("Location with name '" + locationName + "' not found");
		};
		if (optStream.isEmpty()) {
			throw new ResourceNotFoundException("Stream with name '" + streamName + "' not found");
		};
		return cvTemplateRepo.findByLocationAndStream(optLocation.get(), optStream.get());
	}

	public CVTemplate addCVTemplate(CVTemplate CVTemplate) {
		return cvTemplateRepo.save(CVTemplate);
	}

	public CVTemplate updateCVTemplate(CVTemplate CVTemplate, int id) {
		Optional<CVTemplate> optCVTemplate = cvTemplateRepo.findById(id);
		if (optCVTemplate.isEmpty()) {
			throw new ResourceNotFoundException("CVTemplate with id '" + id + "' not found");
		}
		CVTemplate.setId(id);
		return cvTemplateRepo.save(CVTemplate);
	}

	public void deleteCVTemplate(int id) {
		Optional<CVTemplate> optCVTemplate = cvTemplateRepo.findById(id);
		if (optCVTemplate.isEmpty()) {
			throw new ResourceNotFoundException("CVTemplate with id '" + id + "' not found");
		}
		cvTemplateRepo.deleteById(id);
	}

}
