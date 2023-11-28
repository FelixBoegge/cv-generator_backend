package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.ProfilePicture;

public interface ProfilePictureRepository extends JpaRepository<ProfilePicture, Integer> {
	
	Optional<ProfilePicture> getProfilePictureById (int id);
	
}
