package com.fdmgroup.CVGenerator.security;

import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.service.UserService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.HashSet;

@Component
@RequiredArgsConstructor
public class CustomAuthProvider implements AuthenticationProvider {
    @Autowired
    private final UserService userService;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        User user = userService.getUserByEmail(authentication.getName());
        System.out.println(authentication.getCredentials());
        if (user == null) {
            throw new BadCredentialsException("Username not found.");
        }
        if (/*!authentication.getCredentials().equals(user.getPassword()) ||*/ !authentication.getCredentials().equals(user.getSecurityAnswer())) {
            throw new BadCredentialsException("Wrong password or security answer not matching.");
        }
        Collection<GrantedAuthority> authorities = new HashSet<GrantedAuthority>();
        GrantedAuthority grantedAuthority = new GrantedAuthority() {
            @Override
            public String getAuthority() {
                return user.getRole();
            }
        };
        authorities.add(grantedAuthority);
        return new UsernamePasswordAuthenticationToken(authentication.getName(), user.getPassword(), authorities);
    }

    @Override
    public boolean supports(Class<?> arg0) {
        return true;
    }
}
