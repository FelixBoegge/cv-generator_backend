package com.fdmgroup.CVGenerator.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * LoginResponse represents data of login response (@see AuthController)
 */
@Getter
@Setter
@Builder	//(Lombok) adds builder() method which creates object of this class (instead of normal new syntax)
public class LoginResponse {
	
	private final String accessToken;

	public LoginResponse(String accessToken) {
		this.accessToken = accessToken;
	}
	
}
