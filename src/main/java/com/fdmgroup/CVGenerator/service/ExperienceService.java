package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.Experience;
import com.fdmgroup.CVGenerator.repository.ExperienceRepository;

@Service
public class ExperienceService {

	 private final ExperienceRepository experienceRepo;
	    public ExperienceService(ExperienceRepository experienceRepo) {
	        super();
	        this.experienceRepo = experienceRepo;
	    }
	    
	    public List<Experience> getAllExperience() {
	        return experienceRepo.findAll();
	    }   
	    
	    public Experience getExperienceById(int id) {
	        Optional<Experience> experienceOptional = experienceRepo.findById(id);
	        if (experienceOptional.isEmpty()) {
	        	throw new ResourceNotFoundException("Experience with id: " + id + " not found.");
	        }
	        return experienceOptional.get();
	    }
	    
	    public Experience addExperience(Experience experience) {
	        return experienceRepo.save(experience);
	    }
	    
	    public Experience updateExperienceById (Experience experience, int id) {
	        Optional<Experience> experienceOptional = experienceRepo.findById(id);
	        if (experienceOptional.isEmpty()) {
	        	throw new ResourceNotFoundException("Experience with id: " + id + " not found.");
	        }
	        experience.setId(id);
	        return experienceRepo.save(experience);
	    }
	    
		public void deleteExperienceById(int id) {
			Optional<Experience> experienceOptional = experienceRepo.findById(id);
			if (experienceOptional.isEmpty()) {
				throw new ResourceNotFoundException("Experience with id: " + id + " not found.");
			}
			experienceRepo.deleteById(id);
		}
		
		public Experience findExperienceByCompanyName (String name) {
	        Optional<Experience> experienceOptional = experienceRepo.findExperienceByCompanyName(name);
	        if(experienceOptional.isEmpty()) {
	        	throw new ResourceNotFoundException("Experience not found with company name: " + name);
	        }
	        return experienceOptional.get();
	    }
	    	    
}
