package com.fdmgroup.CVGenerator.security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.fdmgroup.CVGenerator.service.UserService;

import lombok.RequiredArgsConstructor;

/**
 * CustomUserDetailsService loads user from database data (entity) and gives it to framework (UserPrincipal).
 */
@Component
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
	
	private final UserService userService;

	
	//Method looks for user in database and if it found user, transforms it and returns it as UserPrincipal
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		var user = userService.getUserByEmail(username);
		return UserPrincipal.builder()
				.userId(user.getId())
				.userEmail(user.getEmail())
				.authorities(List.of(new SimpleGrantedAuthority(user.getRole())))	//authorities are UserPrinciple list of granted authorities (roles), and User (entity) has users role
				.password(user.getPassword())
				.build();

	}
	
	

}
