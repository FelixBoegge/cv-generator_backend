package com.fdmgroup.CVGenerator.controller;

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
import com.fdmgroup.CVGenerator.service.AuthService;
import com.fdmgroup.CVGenerator.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/api/v1/auth")
@RequiredArgsConstructor	//(Lombok) creates constructors for us (initializes final properties)
@CrossOrigin(origins="http://localhost:3000")
public class AuthController {
	

	private final AuthService authService;
	private final UserService userService;
	
	
//	public AuthController(JwtIssuer jwtIssuer, AuthenticationManager authenticationManager) {
//		this.jwtIssuer = jwtIssuer;
//		this.authenticationManager = authenticationManager;
//	}
	

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody @Validated LoginRequest request) {
		LoginResponse loginResponse = authService.attemptLogin(request.getEmail(), request.getPassword());
		User userLoggingIn = userService.getUserByEmail(request.getEmail());
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(loginResponse);
				
	}
	
}
