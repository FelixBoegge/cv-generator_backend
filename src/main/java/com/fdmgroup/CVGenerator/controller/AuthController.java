package com.fdmgroup.CVGenerator.controller;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.model.LoginRequest;
import com.fdmgroup.CVGenerator.model.LoginResponse;
import com.fdmgroup.CVGenerator.security.JwtIssuer;
import com.fdmgroup.CVGenerator.security.UserPrincipal;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/api/v1/auth")
@RequiredArgsConstructor	//(Lombok) creates constructors for us (initializes final properties)
@CrossOrigin(origins="http://localhost:3000")
public class AuthController {
	

	private final JwtIssuer jwtIssuer; //Lombok creates constructor which initializes this property
	private final AuthenticationManager authenticationManager;
	
	
//	public AuthController(JwtIssuer jwtIssuer, AuthenticationManager authenticationManager) {
//		this.jwtIssuer = jwtIssuer;
//		this.authenticationManager = authenticationManager;
//	}
	

	@PostMapping("/login")
	public LoginResponse login(@RequestBody @Validated LoginRequest request) {
		var authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
		);
		SecurityContextHolder.getContext().setAuthentication(authentication);
		var principal = (UserPrincipal) authentication.getPrincipal();
		
		var roles = principal.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
	
		var token = jwtIssuer.issue(principal.getUserId(), principal.getUserEmail(), roles);
		return new LoginResponse(token);
	}
	
}
