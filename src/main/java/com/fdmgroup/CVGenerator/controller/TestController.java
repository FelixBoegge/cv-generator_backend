package com.fdmgroup.CVGenerator.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.security.UserPrincipal;
import com.fdmgroup.CVGenerator.service.UserService;

@RestController
@RequestMapping("api/v1/test")
public class TestController {
	
	private final UserService userService;
	
	public TestController(UserService userService) {
		this.userService = userService;
	}

	
	@GetMapping
	public ResponseEntity<List<User>> getAllUsers(@AuthenticationPrincipal UserPrincipal principal) {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(userService.getAllUser());
	}

}