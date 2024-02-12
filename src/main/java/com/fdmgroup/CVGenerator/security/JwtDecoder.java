package com.fdmgroup.CVGenerator.security;

import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

import lombok.RequiredArgsConstructor;

/**
 * JwtProperties is class which decodes token (and verifies sign of token)
 * 
 * @param object of class JwtProperties which stores secret key which (hashed)
 *               is sign of token
 */
@Component
@RequiredArgsConstructor // (Lombok) creates constructors for us (initializes final properties)
public class JwtDecoder {

	private final JwtProperties properties; // in properties we have

	/**
	 * Method verifies sign of passed token against hashed secret key. If
	 * verification was successful method returns object of class DecodedJwt which
	 * contains all data decoded decoded from passed token.
	 * 
	 * @param String token - hashed information
	 * @return object of class DecodedJWT which contains information decoded from
	 *         String token)
	 */
	public DecodedJWT decode(String token) {
		return JWT.require(Algorithm.HMAC256(properties.getSecretKey())) // we get secret key, hash it with the same
																			// algorithm we used in JwtIssuer
				.build() // build JWT class object
				.verify(token); // and verify if sign in passed token maches our secret key
	}

}
