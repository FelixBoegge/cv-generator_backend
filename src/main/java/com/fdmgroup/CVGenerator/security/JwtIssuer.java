package com.fdmgroup.CVGenerator.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
public class JwtIssuer {

	public String issue(long userId, String userEmail, List<String> userRoles) {
		return JWT.create()
				.withSubject(String.valueOf(userId))	//token with userId
				.withExpiresAt(Instant.now().plus(Duration.of(1, ChronoUnit.DAYS)))	//token expires after one day (should be ~5 minutes, and then refresh)
				.withClaim("e", userEmail)
				.withClaim("a", userRoles)
				.sign(Algorithm.HMAC256("secret"));		//token sign by secret key hashed by algorithm HMAC256
	}
}
