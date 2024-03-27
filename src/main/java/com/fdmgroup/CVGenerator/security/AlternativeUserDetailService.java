package com.fdmgroup.CVGenerator.security;

import com.fdmgroup.CVGenerator.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class AlternativeUserDetailService implements UserDetailsService {
    private final UserService userService;
    @Override
    public UserDetails loadUserByUsername(String mail) throws UsernameNotFoundException {
        var user = userService.getUserByEmail(mail);
        return UserPrincipal.builder()
                .userId(user.getId())
                .userEmail(user.getEmail())
                .authorities(List.of(new SimpleGrantedAuthority(user.getRole())))
                .password(user.getSecurityAnswer())
                .build();
    }
}
