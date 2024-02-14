package com.fdmgroup.CVGenerator.security;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Builder;
import lombok.Getter;

/**
 * UserPrincipal stores basic user data. It represents User (entity) as an
 * Spring Security object. UserPrincipal is later encapsulated in secured
 * AuthenticationToken (@see UserPrincipalAuthenticationToken).
 * 
 * Spring Security doesn't recognize User stored in database (entity) as object
 * of framework, so we need to transform it to UserDetails object (CustomUserDetailsService).
 * 
 * @param int    userId
 * @param String userEmail
 * @param List<? extends GrantedAuthority> authorities
 */
@Getter
@Builder // (Lombok) adds builder() method which creates object of this class (instead of
			// normal new syntax)
public class UserPrincipal implements UserDetails {

	private final int userId;
	private final String userEmail;

	@JsonIgnore
	private final String password;
	
	private final Collection<? extends GrantedAuthority> authorities;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return authorities;
	}

	@Override
	public String getPassword() {
		return password;
	}

	@Override
	public String getUsername() {
		return userEmail;
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}

}
