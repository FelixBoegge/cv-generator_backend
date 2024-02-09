package com.fdmgroup.CVGenerator.security;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

@Component
public class JwtIssuer {
	
	private final JwtProperties properties;
	
	public JwtIssuer(JwtProperties properties) {
		this.properties = properties;
	}

	public String issue(long userId, String userEmail, List<String> userRoles) {
		return JWT.create()
				.withSubject(String.valueOf(userId))	//token with userId
				.withExpiresAt(Instant.now().plus(Duration.of(1, ChronoUnit.DAYS)))	//token expires after one day (should be ~5 minutes, and then refresh)
				.withClaim("e", userEmail)
				.withClaim("a", userRoles)
//				.sign(Algorithm.HMAC256("secret"))		//token sign - "secret" is our secret key and it is hashed by algorithm HMAC256. Never do that!
				.sign(Algorithm.HMAC256(properties.getSecretKey()));	//Instead get secret key from separate class (and finally from application properties)
	}
}
