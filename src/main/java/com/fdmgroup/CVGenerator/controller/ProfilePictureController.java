package com.fdmgroup.CVGenerator.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fdmgroup.CVGenerator.model.ProfilePicture;
import com.fdmgroup.CVGenerator.service.ProfilePictureService;

@RestController
@RequestMapping("/api/v1/profile-picture")
@CrossOrigin(origins = "http://localhost:3000")
public class ProfilePictureController {

    private final ProfilePictureService profilePictureService;

    public ProfilePictureController(ProfilePictureService profilePictureService) {
        this.profilePictureService = profilePictureService;
    }

    @PostMapping("/upload")
    public ResponseEntity<ProfilePicture> uploadProfilePicture(@RequestParam("file") MultipartFile file) {
        ProfilePicture profilePicture = profilePictureService.saveProfilePicture(file);
        return ResponseEntity.status(HttpStatus.CREATED).body(profilePicture);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfilePicture> getProfilePictureById(@PathVariable int id) {
        ProfilePicture profilePicture = profilePictureService.getProfilePictureById(id);
        return ResponseEntity.status(HttpStatus.OK).body(profilePicture);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfilePicture(@PathVariable int id) {
        profilePictureService.deleteProfilePictureById(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}