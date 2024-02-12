package com.fdmgroup.CVGenerator.security;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

// It allows us to configure secret key in application properties and change it depending on environment (instead of keeping secret key in code in IwtIssuer class)
@Configuration
@ConfigurationProperties("security.jwt")	//secret key is in application properties under tags: security, jwt
public class JwtProperties {
	private String secretKey;

	public String getSecretKey() {
		return secretKey;
	}

	public void setSecretKey(String secretKey) {
		this.secretKey = secretKey;
	}
	
}
