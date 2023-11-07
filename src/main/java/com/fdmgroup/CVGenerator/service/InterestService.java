package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.Interest;
import com.fdmgroup.CVGenerator.repository.InterestRepository;

@Service
public class InterestService {

	private final InterestRepository interestRepo;
    public InterestService(InterestRepository interestRepo) {
        super();
        this.interestRepo = interestRepo;
    }
    
    public List<Interest> getAllInterest() {
        return interestRepo.findAll();
    }
	
    public Interest getInterestById(int id) {
        Optional<Interest> interestOptional = interestRepo.findById(id);
        if (interestOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Interest with id: " + id + " not found.");
        }
        return interestOptional.get();
    }
    
    public Interest addInterest(Interest interest) {
        return interestRepo.save(interest);
    }
    
    public Interest updateInterestById (Interest interest, int id) {
        Optional<Interest> interestOptional = interestRepo.findById(id);
        if (interestOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Interest with id: " + id + " not found.");
        }
        interest.setId(id);
        return interestRepo.save(interest);
    }
    
	public void deleteInterestById(int id) {
		Optional<Interest> interestOptional = interestRepo.findById(id);
		if (interestOptional.isEmpty()) {
			throw new ResourceNotFoundException("Interest with id: " + id + " not found.");
		}
		interestRepo.deleteById(id);
	}
	
	public Interest findInterestByInterestName (String interestName) {
        Optional<Interest> interestOptional = interestRepo.findInterestByInterestName(interestName);
        if(interestOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Interest not found with name: " + interestName);
        }
        return interestOptional.get();
    }
	
}
