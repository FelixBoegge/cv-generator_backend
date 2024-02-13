package com.fdmgroup.CVGenerator.security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.fdmgroup.CVGenerator.service.UserService;

@Component
public class CustomUserDetailsService implements UserDetailsService {
	
	private final UserService userService;
	
	public CustomUserDetailsService(UserService userService) {
		super();
		this.userService = userService;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		var user = userService.getUserByEmail(username);
		return UserPrincipal.builder()
				.userId(user.getId())
				.userEmail(user.getEmail())
				.authorities(List.of(new SimpleGrantedAuthority(user.getRole().getRoleName())))
				.password(user.getPassword())
				.build();

	}
	
	

}
