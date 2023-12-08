package com.fdmgroup.CVGenerator.controller;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.CVTemplate;
import com.fdmgroup.CVGenerator.model.ProfilePicture;
import com.fdmgroup.CVGenerator.service.CVTemplateService;
import com.fdmgroup.CVGenerator.service.ProfilePictureService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.http.HttpHeaders;


@RestController
@RequestMapping("/api/v1/profile-picture")
@CrossOrigin(origins = "http://localhost:3000")
public class ProfilePictureController {
	
	// Dependency injection for ProfilePicture and CVTemplate services
		private final ProfilePictureService profilePictureService;
		private final CVTemplateService cvTemplateService;
		
		public ProfilePictureController(ProfilePictureService profilePictureService, CVTemplateService cvTemplateService) {
			this.profilePictureService = profilePictureService;
			this.cvTemplateService = cvTemplateService;
	}
		
		@PostMapping(value = "/upload/{cvTemplateId}", consumes = MediaType.APPLICATION_JSON_VALUE)
		public ResponseEntity<String> uploadProfilePicture(
				 @RequestBody ProfilePicture profilePicture,
				 @PathVariable Integer cvTemplateId) {
			
		 if (profilePicture == null || profilePicture.getBase64() == null || profilePicture.getBase64().length == 0) {
			 return ResponseEntity.badRequest().body("Empty Base64 string");
		 }
		 
		 if (profilePicture.getType() == null || profilePicture.getType().isEmpty()) {
			 return ResponseEntity.badRequest().body("Image type is required");
	     }
		
		 CVTemplate cvTemplate = cvTemplateService.getCVTemplateById(cvTemplateId);
		 
		 if (cvTemplate == null) {
		 		return ResponseEntity.badRequest().body("No CVTemplate with the given ID was found");
		 }
		 
		 profilePicture.setCvTemplate(cvTemplate);
		 
		 cvTemplate.setProfilePicture(profilePicture);
		
		 profilePicture = profilePictureService.save(profilePicture);
		 
		 	return ResponseEntity.ok("Image saved successfully");
		}
		
		@GetMapping("/{profilePictureId}")
		public ResponseEntity<byte[]> getProfilePictureById(@PathVariable int profilePictureId,
				@RequestHeader(value = "Content-Type", defaultValue = "image/png") String contentType) {
		 
		ProfilePicture profilePicture = profilePictureService.getProfilePictureById(profilePictureId);
		 
		if (profilePicture == null || profilePicture.getBase64() == null || profilePicture.getBase64().length == 0) {
			return ResponseEntity.notFound().build();
		}
		
		HttpHeaders headers = new HttpHeaders();
		
		headers.setContentType(MediaType.parseMediaType(contentType));
		
		return new ResponseEntity<>(profilePicture.getBase64(), headers, HttpStatus.OK);
		}
		
		@DeleteMapping("/{profilePictureId}")
		public ResponseEntity<String> deleteProfilePictureById(@PathVariable int profilePictureId) {
			
		ProfilePicture profilePicture = profilePictureService.getProfilePictureById(profilePictureId);
		
		if (profilePicture == null) {
			return ResponseEntity.notFound().build();
		}
		
		profilePictureService.deleteProfilePictureById(profilePictureId);
	
			return ResponseEntity.ok("Profile picture deleted successfully");
		}

}
