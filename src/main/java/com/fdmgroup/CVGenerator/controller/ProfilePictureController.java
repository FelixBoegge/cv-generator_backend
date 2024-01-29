package com.fdmgroup.CVGenerator.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import com.fdmgroup.CVGenerator.model.CVTemplate;
import com.fdmgroup.CVGenerator.model.ProfilePicture;
import com.fdmgroup.CVGenerator.service.CVTemplateService;
import com.fdmgroup.CVGenerator.service.ProfilePictureService;
import org.springframework.http.MediaType;
import org.springframework.http.HttpHeaders;


@RestController
@RequestMapping("/api/v1/profile-picture")
@CrossOrigin(origins = "http://localhost:3000")
public class ProfilePictureController {
	
	// Dependency injection for ProfilePicture and CVTemplate services
		private final ProfilePictureService profilePictureService;
		private final CVTemplateService cvTemplateService;
		
		/**
		 * Controller for managing profile pictures associated with CV templates.
		 * 
		 * @param profilePictureService The service for handling profile picture operations.
		 * @param cvTemplateService The service for handling CV template operations.
		 */
		public ProfilePictureController(ProfilePictureService profilePictureService, CVTemplateService cvTemplateService) {
			this.profilePictureService = profilePictureService;
			this.cvTemplateService = cvTemplateService;
	}
	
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
				 @PathVariable Integer cvTemplateId) {
			
		 if (profilePicture == null || profilePicture.getBase64() == null || profilePicture.getBase64().length == 0) {
			 return ResponseEntity.badRequest().body("Empty Base64 string");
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
		
		/**
		 * Retrieves a profile picture by its ID.
		 * 
		 * @param profilePictureId ID of the profile picture to retrieve.
		 * @param contentType Content type of the response image (default: image/png).
		 * @return ResponseEntity with the profile picture as byte array or a not found error.
		 */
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
		
		/**
     	* Deletes a profile picture by its ID.
     	* 
     	* @param profilePictureId ID of the profile picture to delete.
     	* @return ResponseEntity with a success message or a not found error.
     	*/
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
