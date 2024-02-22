package com.fdmgroup.CVGenerator.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * LoginRequest represents data of login request (@see AuthController)
 */
@Getter
@Setter
@NoArgsConstructor
public class LoginRequest {
	
	private String email;
	private String password;
	

	public LoginRequest(String email, String password) {
		this.email = email;
		this.password = password;
	}

}
