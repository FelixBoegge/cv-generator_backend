package com.fdmgroup.CVGenerator.model;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder	//(Lombok) adds builder() method which creates object of this class (instead of normal new syntax)
public class LoginResponse {
	private final String accessToken;

	public LoginResponse(String accessToken) {
		this.accessToken = accessToken;
	}
	
	
}
