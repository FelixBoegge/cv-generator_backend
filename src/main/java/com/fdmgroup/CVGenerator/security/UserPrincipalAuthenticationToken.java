package com.fdmgroup.CVGenerator.security;

import org.springframework.security.authentication.AbstractAuthenticationToken;

/**
 * @param UserPrincipal
 */
public class UserPrincipalAuthenticationToken extends AbstractAuthenticationToken {
	
	private final UserPrincipal principal;

	/**
	 * Creates object of class UserPrincipalAuthenticationToken and sets isAuthenticated property to true
	 * @param object of class UserPrincipal
	 */
	public UserPrincipalAuthenticationToken(UserPrincipal principal) {
		super(principal.getAuthorities());	//super constructor needs authorities list which we get from UserPrincipal
		this.principal = principal;
		setAuthenticated(true);
	}

	@Override
	public Object getCredentials() {
		return null;
	}

	@Override
	/**
	 * @return object of class UserPrincipal
	 */
	public UserPrincipal getPrincipal() {
		return principal;
	}


}
