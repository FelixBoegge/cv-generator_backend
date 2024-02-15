package com.fdmgroup.CVGenerator.security;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import lombok.RequiredArgsConstructor;

/**
 * JwtIssuer creates hashed tokens with user data (userId, userEmail, userRoles,
 * expiry date, sign)
 * 
 * @param object of class JwtProperties which stores secret key which (hashed)
 *               is sign of token
 */
@Component
@RequiredArgsConstructor // (Lombok) creates constructors for us (initializes final properties)
public class JwtIssuer {

	private final JwtProperties properties; // Lombok creates constructor which initializes this property

	/**
	 * Method creates hashed token
	 * 
	 * @param userId
	 * @param userEmail
	 * @param userRoles
	 * @return String issue which is generated token containing userId, userEmail
	 *         (under key "e"), userRoles (under key "a"), expiry time (1 day) and
	 *         sign (hashed secret key)
	 */
	public String issue(long userId, String userEmail, List<String> userRoles) {
		return JWT.create().withSubject(String.valueOf(userId)) // token with userId
				.withExpiresAt(Instant.now().plus(Duration.of(1, ChronoUnit.DAYS))) // token expires after one day
																					// (should be ~5 minutes, and then
																					// refresh)
				.withClaim("email", userEmail).withClaim("a", userRoles)
//				.sign(Algorithm.HMAC256("secret"))		//token sign - "secret" is our secret key and it is hashed by algorithm HMAC256. Never do that!
				.sign(Algorithm.HMAC256(properties.getSecretKey())); // Instead get secret key from separate class (and
																		// finally from application properties)
	}
}
