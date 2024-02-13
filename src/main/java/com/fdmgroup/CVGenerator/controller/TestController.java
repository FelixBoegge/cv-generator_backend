package com.fdmgroup.CVGenerator.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.security.UserPrincipal;

@RestController
@RequestMapping("api/v1/test")
public class TestController {
	
	// needs authentication but every role can access
	@GetMapping("/secured")
	public ResponseEntity<String> getAllUsers(@AuthenticationPrincipal UserPrincipal principal) {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body("If you see this, you are logged in with any user role.\nYou are:  "
						+ principal.getUserEmail()
						+ " with ID: "
						+ principal.getUserId()
						+ " and role: "
						+ principal.getAuthorities());
	}
	
	// needs authentication and only admins can access
	@GetMapping("/admin")
	public ResponseEntity<String> getAllInterests(@AuthenticationPrincipal UserPrincipal principal) {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body("If you see this, you are logged in with admin user role.\nYou are: "
						+ principal.getUserEmail()
						+ " with ID: "
						+ principal.getUserId()
						+ " and role: "
						+ principal.getAuthorities());
	}

}
	
	
	
	
	
	
	