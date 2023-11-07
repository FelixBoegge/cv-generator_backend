package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.Hobby;
import com.fdmgroup.CVGenerator.repository.HobbyRepository;

@Service
public class HobbyService {

	private final HobbyRepository hobbyRepo;
    public HobbyService(HobbyRepository hobbyRepo) {
        super();
        this.hobbyRepo = hobbyRepo;
    }
    
    public List<Hobby> getAllHobby() {
        return hobbyRepo.findAll();
    }
	
    public Hobby getHobbyById(int id) {
        Optional<Hobby> hobbyOptional = hobbyRepo.findById(id);
        if (hobbyOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Hobbies with id: " + id + " not found.");
        }
        return hobbyOptional.get();
    }
    
    public Hobby addHobby(Hobby hobby) {
        return hobbyRepo.save(hobby);
    }
    
    public Hobby updateHobbyById (Hobby hobby, int id) {
        Optional<Hobby> hobbyOptional = hobbyRepo.findById(id);
        if (hobbyOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Hobbies with id: " + id + " not found.");
        }
        hobby.setId(id);
        return hobbyRepo.save(hobby);
    }
    
	public void deleteHobbyById(int id) {
		Optional<Hobby> hobbyOptional = hobbyRepo.findById(id);
		if (hobbyOptional.isEmpty()) {
			throw new ResourceNotFoundException("Hobbie with id: " + id + " not found.");
		}
		hobbyRepo.deleteById(id);
	}
	
	public Hobby findHobbyByHobbyName (String hobbyName) {
        Optional<Hobby> hobbyOptional = hobbyRepo.findHobbyByHobbyName(hobbyName);
        if(hobbyOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Hobby not found with name: " + hobbyName);
        }
        return hobbyOptional.get();
    }
	
}
