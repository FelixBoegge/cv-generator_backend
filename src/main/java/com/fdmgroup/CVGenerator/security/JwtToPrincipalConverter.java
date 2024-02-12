package com.fdmgroup.CVGenerator.security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import com.auth0.jwt.interfaces.DecodedJWT;

@Component
public class JwtToPrincipalConverter {
	
	public UserPrincipal prince;
	
	public void get() {
		prince.getUsername();
	}
	
	public UserPrincipal convert(DecodedJWT jwt) {
		return UserPrincipal.builder()
				.userId(Long.valueOf(jwt.getSubject()))
				.userEmail(jwt.getClaim("e").asString())
				.authorities(extractedAuthoritiesFromClaim(jwt))
				.build();
	}
	
	
	private List<SimpleGrantedAuthority> extractedAuthoritiesFromClaim(DecodedJWT jwt) {
		var claim = jwt.getClaim("a");
		if (claim.isNull() || claim.isMissing()) return List.of();
		return claim.asList(SimpleGrantedAuthority.class);
	}

}
