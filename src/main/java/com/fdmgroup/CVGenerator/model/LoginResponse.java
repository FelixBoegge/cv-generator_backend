package com.fdmgroup.CVGenerator.model;

public class LoginResponse {

	private final String accessToken;
	
	public LoginResponse(String accessToken) {
		this.accessToken = accessToken;
	}

	public LoginResponse() {
		this.accessToken = null;
	}

	public String getAccessToken() {
		return accessToken;
	}
}
