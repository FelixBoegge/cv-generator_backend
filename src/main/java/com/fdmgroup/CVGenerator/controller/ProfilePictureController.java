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

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.CVTemplate;
import com.fdmgroup.CVGenerator.model.ProfilePicture;
import com.fdmgroup.CVGenerator.service.CVTemplateService;
import com.fdmgroup.CVGenerator.service.ProfilePictureService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;

@RestController
@RequestMapping("/api/v1/profile-picture")
@CrossOrigin(origins = "http://localhost:3000")
public class ProfilePictureController {
	
	private final ProfilePictureService profilePictureService;
	private final CVTemplateService cvTemplateService;

	public ProfilePictureController(ProfilePictureService profilePictureService, CVTemplateService cvTemplateService) {
        this.profilePictureService = profilePictureService;
        this.cvTemplateService = cvTemplateService;
    }
	
    @PostMapping("/upload/{cvTemplateId}")
    public ResponseEntity<String> uploadPicture(@RequestParam("pictureFile") MultipartFile file,
    		@PathVariable("cvTemplateId") Integer cvTemplateId) {
        try {
            CVTemplate cvTemplate = cvTemplateService.getCVTemplateById(cvTemplateId);
            System.out.println("Original picture byte size - " + file.getBytes().length);
            ProfilePicture profilePicture = new ProfilePicture(
                    file.getBytes(), cvTemplate, file.getContentType());
            profilePicture = profilePictureService.save(profilePicture);     
            
            return ResponseEntity.status(HttpStatus.CREATED).body("Profile picture uploaded successfully with ID: " + profilePicture.getId());
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error uploading profile picture");
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("CVTemplate not found");
        }
    }
    
    @GetMapping(value = "/getAsProfilePicture/{profilePictureId}", produces = { MediaType.IMAGE_JPEG_VALUE, MediaType.IMAGE_PNG_VALUE })
    public ResponseEntity<byte[]> getProfilePicture(@PathVariable("profilePictureId") Integer profilePictureId) throws IOException {
        try {
            ProfilePicture profilePicture = profilePictureService.getProfilePictureById(profilePictureId);
            return ResponseEntity.ok().contentType(getMediaType(profilePicture.getType())).body(profilePicture.getData());
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfilePicture(@PathVariable int id) {
        try {
            profilePictureService.deleteProfilePictureById(id);
            return ResponseEntity.status(HttpStatus.OK).build();
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    private MediaType getMediaType(String contentType) {
        switch (contentType.toLowerCase()) {
            case "image/jpeg":
                return MediaType.IMAGE_JPEG;
            case "image/png":
                return MediaType.IMAGE_PNG;
            default:
                return MediaType.APPLICATION_OCTET_STREAM;
        }
    }
    
}
	
	
//    private final ProfilePictureService profilePictureService;
//
//    public ProfilePictureController(ProfilePictureService profilePictureService) {
//        this.profilePictureService = profilePictureService;
//    }
//
//    @PostMapping("/upload")
//    public ResponseEntity<ProfilePicture> uploadProfilePicture(@RequestParam("file") MultipartFile file) {
//        ProfilePicture profilePicture = profilePictureService.saveProfilePicture(file);
//        return ResponseEntity.status(HttpStatus.CREATED).body(profilePicture);
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<ProfilePicture> getProfilePictureById(@PathVariable int id) {
//        ProfilePicture profilePicture = profilePictureService.getProfilePictureById(id);
//        return ResponseEntity.status(HttpStatus.OK).body(profilePicture);
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteProfilePicture(@PathVariable int id) {
//        profilePictureService.deleteProfilePictureById(id);
//        return ResponseEntity.status(HttpStatus.OK).build();
//    }
