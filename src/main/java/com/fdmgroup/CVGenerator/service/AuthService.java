package com.fdmgroup.CVGenerator.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.model.LoginResponse;
import com.fdmgroup.CVGenerator.security.JwtIssuer;
import com.fdmgroup.CVGenerator.security.UserPrincipal;

import lombok.RequiredArgsConstructor;

/**
 * AuthService tries to authenticate user (by email address and password) and return authentication token if succeed.
 */
@Service
@RequiredArgsConstructor
public class AuthService {
	
	private final JwtIssuer jwtIssuer; //Lombok creates constructor which initializes this property
	private final AuthenticationManager authenticationManager;

	public LoginResponse attemptLogin(String email, String password) {
		var authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(email, password)
		);
		SecurityContextHolder.getContext().setAuthentication(authentication);
		var principal = (UserPrincipal) authentication.getPrincipal();
		
		var roles = principal.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
	
		var token = jwtIssuer.issue(principal.getUserId(), principal.getUserEmail(), roles);
		return LoginResponse.builder()
				.accessToken(token)
				.build();
	}
	
}
