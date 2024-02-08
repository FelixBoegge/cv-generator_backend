package com.fdmgroup.CVGenerator.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.model.LoginRequest;
import com.fdmgroup.CVGenerator.model.LoginResponse;
import com.fdmgroup.CVGenerator.security.JwtIssuer;

@RestController
@RequestMapping(value = "/api/v1/auth")
@CrossOrigin(origins="http://localhost:3000")
public class AuthController {
	
	private final JwtIssuer jwtIssuer;
	
	public AuthController(JwtIssuer jwtIssuer) {
		this.jwtIssuer = jwtIssuer;
	}

	@PostMapping("/login")
	public LoginResponse login(@RequestBody @Validated LoginRequest request) {		
		var token = jwtIssuer.issue(1L, request.getEmail(), List.of("USER"));
		return new LoginResponse(token);
	}
}
