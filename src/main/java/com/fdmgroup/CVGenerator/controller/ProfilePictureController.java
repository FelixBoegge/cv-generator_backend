package com.fdmgroup.CVGenerator.controller;

import java.io.IOException;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fdmgroup.CVGenerator.message.ResponseMessage;
import com.fdmgroup.CVGenerator.model.ProfilePicture;
import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.security.UserPrincipal;
import com.fdmgroup.CVGenerator.service.ProfilePictureService;
import com.fdmgroup.CVGenerator.service.UserService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/v1/profile-picture")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class ProfilePictureController {
	
	private final ProfilePictureService profilePictureService;
	private final UserService userService;

	
	/**
	 * Uploads a profile picture
	 * 
	 * @param profilePicture The profile picture data including base64 encoded image.
	 * @param cvTemplateId ID of the CV template associated with the profile picture.
	 * @return ResponseEntity with a success message or error message.
	 */
	// add user profilePicture
    @PostMapping
    public ResponseEntity<ResponseMessage> addProfilePicture(
    	@AuthenticationPrincipal UserPrincipal principal,
    	@RequestParam("fileData") MultipartFile file) {
    	
    	String message = "";
    	
    	if (file == null) {
    		return ResponseEntity
   				 .status(HttpStatus.NO_CONTENT)
   				 .build();
   	 	}
    	
    	User userToAddPictureTo = userService.getUserByEmail(principal.getUserEmail());
    	
    	// if the user already has a profile picture, delete it
    	if (userToAddPictureTo.getProfilePicture() != null) {
    		profilePictureService.deleteProfilePictureById(userToAddPictureTo.getProfilePicture().getId());
    	}
    	
    	// construct profile picture from sent file
    	try {
    		String fileName = StringUtils.cleanPath(file.getOriginalFilename());
    		ProfilePicture profilePicture = new ProfilePicture(fileName, file.getContentType(), file.getBytes());
    		
    		userToAddPictureTo.setProfilePicture(profilePicture);
    		userService.updateUserByEmail(userToAddPictureTo, principal.getUserEmail());    		
    		message = "Uploaded file successfully: " + file.getOriginalFilename();
    		return ResponseEntity
        			.status(HttpStatus.OK)
        			.body(new ResponseMessage(message));
    		
    	} catch (IOException exception) {
    		message = "Uploading file failed: " + file.getOriginalFilename() + "!";
    		return ResponseEntity
    				.status(HttpStatus.EXPECTATION_FAILED)
    				.body(new ResponseMessage(message));
    	}
    }
    
    
    // get profilePicture by user
    @GetMapping
    public ResponseEntity<byte[]> getProfilePictureByUser(@AuthenticationPrincipal UserPrincipal principal) {
    	User userToGetPictureFrom = userService.getUserByEmail(principal.getUserEmail());
    	ProfilePicture profilePicture = userToGetPictureFrom.getProfilePicture();
    	if (profilePicture == null) {
    		return ResponseEntity
    				.status(HttpStatus.OK)
    				.body(new byte[0]);
    	}
	    return ResponseEntity
	    		.status(HttpStatus.OK)
	    		.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + profilePicture.getFileName() + "\"")
	    		.body(profilePicture.getImageData());
	    }

}
