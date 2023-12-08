package com.fdmgroup.CVGenerator.service;

import java.io.IOException;

import org.springframework.stereotype.Service;
import java.util.Optional;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.ProfilePicture;
import com.fdmgroup.CVGenerator.repository.ProfilePictureRepository;

@Service
public class ProfilePictureService {

	private final ProfilePictureRepository profilePictureRepo;
	
	public ProfilePictureService(ProfilePictureRepository profilePictureRepo) {
		super();
		this.profilePictureRepo = profilePictureRepo;
	}
	
	public ProfilePicture save(ProfilePicture profilePicture) {
		return profilePictureRepo.save(profilePicture);
	}
	
	public void deleteProfilePictureById(int id) {
		profilePictureRepo.deleteById(id);
	}
	
	public ProfilePicture getProfilePictureById(int id) {
		return profilePictureRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Profile picture not found with id: " + id));
	}
	
}
