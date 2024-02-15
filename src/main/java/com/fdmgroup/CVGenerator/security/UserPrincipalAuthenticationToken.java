package com.fdmgroup.CVGenerator.security;

import org.springframework.security.authentication.AbstractAuthenticationToken;

/**
 * UserPrincipalAuthenticationToken is class which wraps UserPrincipal object.
 * 
 * @param UserPrincipal
 */
public class UserPrincipalAuthenticationToken extends AbstractAuthenticationToken {

	private final UserPrincipal principal;

	/**
	 * Method encapsulates object of class UserPrincipal (representation of User
	 * recognized by Spring Security) into object of secured class
	 * UserPrincipalAuthenticationToken and sets isAuthenticated property to
	 * true (authenticates user)
	 * 
	 * @param object of class UserPrincipal which is representation of User used by
	 *               Spring Security
	 */
	public UserPrincipalAuthenticationToken(UserPrincipal principal) {
		super(principal.getAuthorities()); // super constructor needs authorities list which we get from UserPrincipal
		this.principal = principal;
		setAuthenticated(true);
	}

	@Override
	public Object getCredentials() {
		return null;
	}

	@Override
	public UserPrincipal getPrincipal() {
		return principal;
	}

}
