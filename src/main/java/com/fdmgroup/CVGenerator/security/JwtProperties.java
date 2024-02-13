package com.fdmgroup.CVGenerator.security;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Getter;
import lombok.Setter;

/**
 * JwtProperties gets secret key from application.properties. Storing the secret
 * key in application.properties allows it to be configured and changed
 * depending ion environment (instead of keeping secret key in code in IwtIssuer
 * class)
 */
@Configuration
@ConfigurationProperties("security.jwt") // secret key is in application properties under tags: security, jwt
@Getter
@Setter
public class JwtProperties {
	private String secretKey;
}
