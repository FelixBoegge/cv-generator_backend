package com.fdmgroup.CVGenerator.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.model.LoginRequest;
import com.fdmgroup.CVGenerator.model.LoginResponse;
import com.fdmgroup.CVGenerator.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/api/v1/auth")
@RequiredArgsConstructor	//(Lombok) creates constructors for us (initializes final properties)
@CrossOrigin(origins="http://localhost:3000")
public class AuthController {
	

	private final AuthService authService;
	
	
//	public AuthController(JwtIssuer jwtIssuer, AuthenticationManager authenticationManager) {
//		this.jwtIssuer = jwtIssuer;
//		this.authenticationManager = authenticationManager;
//	}
	

	@PostMapping("/login")
	public LoginResponse login(@RequestBody @Validated LoginRequest request) {
		return authService.attemptLogin(request.getEmail(), request.getPassword());
	}
	
}
