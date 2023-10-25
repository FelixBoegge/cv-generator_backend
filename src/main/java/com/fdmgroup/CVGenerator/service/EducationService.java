package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.Education;
import com.fdmgroup.CVGenerator.repository.EducationRepository;

@Service
public class EducationService {

	 private final EducationRepository educationRepo;
	    public EducationService(EducationRepository educationRepo) {
	        super();
	        this.educationRepo = educationRepo;
	    }
	    
	    public List<Education> getAllEducation() {
	        return educationRepo.findAll();
	    }   
	    
	    public Education getEducationById(int id) {
	        Optional<Education> educationOptional = educationRepo.findById(id);
	        if (educationOptional.isEmpty()) {
	        	throw new ResourceNotFoundException("Education with id: " + id + " not found.");
	        }
	        return educationOptional.get();
	    }
	    
	    public Education addEducation(Education education) {
	        return educationRepo.save(education);
	    }
	    
	    public Education updateEducationById (Education education, int id) {
	        Optional<Education> educationOptional = educationRepo.findById(id);
	        if (educationOptional.isEmpty()) {
	        	throw new ResourceNotFoundException("Education with id: " + id + " not found.");
	        }
	        education.setId(id);
	        return educationRepo.save(education);
	    }
	    
		public void deleteEducationById(int id) {
			Optional<Education> educationOptional = educationRepo.findById(id);
			if (educationOptional.isEmpty()) {
				throw new ResourceNotFoundException("Education with id: " + id + " not found.");
			}
			educationRepo.deleteById(id);
		}
	    
		public Education findEducationByUniversityName (String name) {
	        Optional<Education> educationOptional = educationRepo.findEducationByUniversityName(name);
	        if(educationOptional.isEmpty()) {
	        	throw new ResourceNotFoundException("Education not found with university name: " + name);
	        }
	        return educationOptional.get();
	    }
		
		
}
