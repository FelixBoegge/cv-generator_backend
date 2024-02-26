package com.fdmgroup.CVGenerator.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.model.LoginRequest;
import com.fdmgroup.CVGenerator.model.LoginResponse;
import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.security.WebSecurityConfig;
import com.fdmgroup.CVGenerator.service.AuthService;
import com.fdmgroup.CVGenerator.service.UserService;

import lombok.RequiredArgsConstructor;

/**
 * AuthController handles HTTP requests related to login user request.
 * It provides endpoint for log in user.
 * @param object of class AuthService
 * @param object of class UserService which retrieves User from database
 */
@RestController
@RequestMapping(value = "/api/v1/auth")
@RequiredArgsConstructor	//(Lombok) creates constructors for us (initializes final properties)
@CrossOrigin(origins="http://localhost:3000")
public class AuthController {
	private final AuthService authService;
//	private final UserService userService;

	/**
	 * Method authenticates user (email address and password) and returns hashed security token.
	 * Security token is needed to access different endpoints (@see WebSecurityConfig) 
	 * @param request
	 * @return ResponseEntity
	 */
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody @Validated LoginRequest request) {
		LoginResponse loginResponse = authService.attemptLogin(request.getEmail(), request.getPassword());
//		HttpHeaders headers = new HttpHeaders();
//		headers.add("Access-Control-Allow-Origin", "http://localhost:3000");
		return ResponseEntity
				.status(HttpStatus.OK)
//				.headers(headers)
				.body(loginResponse);
				
	}
	
}
