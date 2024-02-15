package com.fdmgroup.CVGenerator.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class WebSecurityConfig {
	
	private final JwtAuthenticationFilter jwtAuthenticationFilter;
	private final CustomUserDetailsService customUserDetailsService;

	//Spring Security is enabled by default
	//If there was no this method everything would be restricted
	//We would need to get authorized to enter h2 (redirect to spring security login page) or to use postman (don't know how to authorize in postman)\
	/** 
	 * Method authenticates user
	 * @param object of class HttpSecurity
	 * @return	object of class HttpSecurity.builder
	 * @throws Exception
	 */
	@Bean
	public SecurityFilterChain applicationSecurity(HttpSecurity http) throws Exception {
		// add jwtAuthenticationFilter before anything
		http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);	
		
		http
			.headers(AbstractHttpConfigurer::disable)						//without this browser won't show h2 database
			.cors(AbstractHttpConfigurer::disable)							//only for tutorial
			.csrf(AbstractHttpConfigurer::disable)							//only for tutorial
			.sessionManagement(s -> s.sessionCreationPolicy(
					SessionCreationPolicy.STATELESS))
			.formLogin(AbstractHttpConfigurer::disable)						//it disables spring security login form
			.securityMatcher("/**")											//it makes this configuration work on whole application
			.authorizeHttpRequests(registry -> registry
				.requestMatchers(AntPathRequestMatcher
						.antMatcher("/h2-console/**")).permitAll()			//our database (/h2-console/**) is accessible for all
				.requestMatchers(AntPathRequestMatcher
						.antMatcher("/api/v1/auth/login")).permitAll()		//our login controller is accessible for all
				.requestMatchers(AntPathRequestMatcher
						.antMatcher(HttpMethod.GET, "/api/v1/min-max-number-input")).permitAll()
				.requestMatchers(AntPathRequestMatcher
						.antMatcher("/api/v1/stream-specifics")).permitAll()
				.requestMatchers(AntPathRequestMatcher
						.antMatcher("/api/v1/test/admin")).hasRole("ADMIN")
				.requestMatchers(AntPathRequestMatcher
						.antMatcher("/api/v1/user")).hasRole("ADMIN")
				.requestMatchers(AntPathRequestMatcher
						.antMatcher("/api/v1/cv-template/user/**")).permitAll()
					
				.anyRequest().authenticated()								//anything else requires authentication (it means, at the moment postman is blocked)
			);
		
		return http.build();
	}
	
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	
	@Bean
	public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
		var builder = http.getSharedObject(AuthenticationManagerBuilder.class);
		builder
			.userDetailsService(customUserDetailsService)
			.passwordEncoder(passwordEncoder());
		
		return builder.build();
	}

}





