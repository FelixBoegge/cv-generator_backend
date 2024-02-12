package com.fdmgroup.CVGenerator.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.model.LoginRequest;
import com.fdmgroup.CVGenerator.model.LoginResponse;
import com.fdmgroup.CVGenerator.security.JwtIssuer;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/api/v1/auth")
@RequiredArgsConstructor	//(Lombok) creates constructors for us (initializes final properties)
@CrossOrigin(origins="http://localhost:3000")
public class AuthController {
	
	private final JwtIssuer jwtIssuer;	//Lombok creates constructor which initializes this property

	@PostMapping("/login")
	public LoginResponse login(@RequestBody @Validated LoginRequest request) {		
		var token = jwtIssuer.issue(1L, request.getEmail(), List.of("USER"));
		return LoginResponse.builder().accessToken(token).build();
	}
}
