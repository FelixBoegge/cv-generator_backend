package com.fdmgroup.CVGenerator.service;

import java.io.IOException;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.fdmgroup.CVGenerator.exception.FileStorageExeption;
import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.ProfilePicture;
import com.fdmgroup.CVGenerator.repository.ProfilePictureRepository;

@Service
public class ProfilePictureService {

    private final ProfilePictureRepository profilePictureRepository;

    public ProfilePictureService(ProfilePictureRepository profilePictureRepository) {
        this.profilePictureRepository = profilePictureRepository;
    }

    public ProfilePicture saveProfilePicture(MultipartFile file) {
        try {
            ProfilePicture profilePicture = new ProfilePicture(file.getBytes());
            return profilePictureRepository.save(profilePicture);
        } catch (IOException ex) {
            throw new FileStorageExeption("Could not store file.", ex);
        }
    }

    public ProfilePicture getProfilePictureById(int id) {
        return profilePictureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ProfilePicture"));
    }

    public void deleteProfilePictureById(int id) {
        if (!profilePictureRepository.existsById(id)) {
            throw new ResourceNotFoundException("ProfilePicture");
        }
        profilePictureRepository.deleteById(id);
    }

	public ProfilePicture updateProfilePicture(MultipartFile file, int id) {
	
		return null;
	}
}