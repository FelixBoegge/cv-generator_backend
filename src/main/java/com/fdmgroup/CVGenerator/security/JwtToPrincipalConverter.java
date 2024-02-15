package com.fdmgroup.CVGenerator.security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import com.auth0.jwt.interfaces.DecodedJWT;

/**
 * JwtToPrincipalConverter converts object of class DecodedJWT to object of
 * class UserPrincipal. DecodedJWT object contains information decoded from
 * verified String token with method decode() (@see JwtDecoder).
 * 
 * @param object of class UserPrincipal which...
 */
@Component
public class JwtToPrincipalConverter {

	public UserPrincipal prince;

	public void get() {
		prince.getUsername();
	}

	/**
	 * Method converts object of class DecodedJWT to object of class UserPrincipal.
	 * Method creates object of class UserPrincipal with properties decoded from
	 * token: userId, userEmail, authorities
	 * 
	 * @see JwtIssuer which creates tokens with user data (userId, userEmail,
	 *      userRoles,expiry date, sign)
	 * 
	 * @param object of class DecodedJWT which contains information decoded from
	 *               verified String token (from JwtDecoder)
	 * @return object of class UserPrincipal
	 */
	public UserPrincipal convert(DecodedJWT jwt) {
		return UserPrincipal.builder() // we return UserPrincpal builder (Lombok)
				.userId(Integer.valueOf(jwt.getSubject())) // passing to it ID form decoded token (when we create token in
														// JwtProperties.issue() we use ID as subject, so here we grab
														// this ID from decoded token)
				.userEmail(jwt.getClaim("email").asString()) // and userEmail from decoded token (we added userEmail under
															// key "e" to token in JwtProperties.issue())
				.authorities(extractedAuthoritiesFromClaim(jwt)) // and authorities from decoded token (we added
																	// userRoles
																	// under key "a" to token in JwtProperties.issue())
				.build(); // we build object (Lombok)
	}

	/**
	 * Method extracts Authorities (userRoles in ) from object of class DecodedJWT.
	 * DecodedJWT object contains information decoded from verified String token
	 * with method decode() (@see JwtDecoder).
	 * 
	 * @param object of class DecodedJWT which contains information decoded from
	 *               verified String token (from JwtDecoder)
	 * @return List of SimpleGrantedAuthority or empty List (if there were no
	 *         userRoles in token)
	 */
	private List<SimpleGrantedAuthority> extractedAuthoritiesFromClaim(DecodedJWT jwt) {
		var claim = jwt.getClaim("a"); // get authorities from decoded token (we added userRoles under key "a" to token
										// in JwtProperties.issue())
		if (claim.isNull() || claim.isMissing())
			return List.of(); // if there were no userRoles in token -> we return empty List

		return claim.asList(SimpleGrantedAuthority.class); // we return List of Athorities (userRoles added in
															// JwtProperties.issue())
	}

}
