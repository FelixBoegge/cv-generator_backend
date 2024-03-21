package com.fdmgroup.CVGenerator.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.model.CVTemplate;
import com.fdmgroup.CVGenerator.model.ProfilePicture;
import com.fdmgroup.CVGenerator.service.CVTemplateService;
import com.fdmgroup.CVGenerator.service.ProfilePictureService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/v1/profile-picture")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class ProfilePictureController {
	
	private final ProfilePictureService profilePictureService;
	private final CVTemplateService cvTemplateService;

	
	/**
	 * Uploads a profile picture for a CV template.
	 * 
	 * @param profilePicture The profile picture data including base64 encoded image.
	 * @param cvTemplateId ID of the CV template associated with the profile picture.
	 * @return ResponseEntity with a success message or error message.
	 */
	@PostMapping(value = "/upload/{cvTemplateId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> uploadProfilePicture(
			 @RequestBody ProfilePicture profilePicture,
			 @PathVariable int cvTemplateId) {
		
	 if (profilePicture == null || profilePicture.getBase64() == null || profilePicture.getBase64().length == 0) {
		 return ResponseEntity.badRequest().body("Empty Base64 string");
	 }
	
	 CVTemplate cvTemplate = cvTemplateService.getCVTemplateById(cvTemplateId);
	 
	 if (cvTemplate == null) {
	 		return ResponseEntity.badRequest().body("No CVTemplate with the given ID was found");
	 }
	 
	 
	 cvTemplate.getUser().setProfilePicture(profilePicture);
	 profilePicture = profilePictureService.save(profilePicture);
	 return ResponseEntity.ok("Image saved successfully");
	}

}
