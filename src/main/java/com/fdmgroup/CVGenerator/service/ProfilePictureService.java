package com.fdmgroup.CVGenerator.service;

import java.io.IOException;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.ProfilePicture;
import com.fdmgroup.CVGenerator.repository.ProfilePictureRepository;

import lombok.RequiredArgsConstructor;


/**
 * Service class for managing profile pictures.
 * Handles operations like saving, deleting, and retrieving profile pictures.
 *
 */
@Service
@RequiredArgsConstructor
public class ProfilePictureService {

	private final ProfilePictureRepository profilePictureRepo;
	
	
	public ProfilePicture addProfilePicture(ProfilePicture profilePicture) throws IOException {
		return profilePictureRepo.save(profilePicture);
	}
	
	public ProfilePicture getProfilePictureById(int id) {
		Optional<ProfilePicture> optProfilePictureGet = profilePictureRepo.findById(id);
		if (optProfilePictureGet.isEmpty()) {
			return null;
		}
		return optProfilePictureGet.get();
	}


	public void deleteProfilePictureById(int id) {
		Optional<ProfilePicture> optProfilePictureDelete = profilePictureRepo.findById(id);
		if (optProfilePictureDelete.isEmpty()) {
			throw new ResourceNotFoundException("Profile picture with id: " + id + " not found!");
		}
		profilePictureRepo.deleteById(id);
		
	}
	
}
