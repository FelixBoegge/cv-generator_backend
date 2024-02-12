package com.fdmgroup.CVGenerator.security;

import java.io.IOException;
import java.util.Optional;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

/**
 * JwtAuthenticationFilter retrieves token from HTTP request header and
 * authenticates UserPrincipal
 * 
 * @param object of class JwtDecoder which decodes tokens
 * @param object of class JwtToPrincipalConverter which converts data decoded
 *               from tokens to UserPrincipal boject
 */
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private final JwtDecoder jwtDecoder;
	private final JwtToPrincipalConverter jwtToPrincipalConverter;

	/**
	 * Method extracts authentication token from HTTP request, decodes it, verifies
	 * sign and based on that authenticates user
	 */
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		extractTokenFromRequest(request) // we extract token from request
				.map(jwtDecoder::decode) // does the same as .map(str -> jwtDejwtDecoder.decode(str));
											// for every string found with extractTokenFromRequest(request) -> decode
											// this string (it returns object of class DecodedJWT)
				.map(jwtToPrincipalConverter::convert) // than for every DecodedJWT object -> convert it to
														// UserPrincipal (it returns object of class UserPrincipal)
				.map(UserPrincipalAuthenticationToken::new) // than for every UserPrincipal object -> create with it new
															// UserPrincipalAuthenticationToken object (in constructor we set isAuthenticated = true
				.ifPresent(authentication -> SecurityContextHolder.getContext().setAuthentication(authentication)); // and
																													// if
																													// all
																													// that
																													// worked
																													// ->
																													// setAuthentication()

		filterChain.doFilter(request, response); // IMPORTANT! Without it doesn't work
	}

	/**
	 * Method extracts token from authorization header from HTTP request
	 * 
	 * Header usually looks like: <i>Authorization: Bearer
	 * <b>r21uu4tu293ut.0089u289u3t89.ur234u...</b></i>, and token got from header
	 * looks like <i>Bearer <b>r21uu4tu293ut.0089u289u3t89.ur234u...</b></i> where
	 * bold part is <b>actual token to decode</b>. So we need to retrieve actual
	 * token with substing() method
	 * 
	 * @param HttpServletRequest request
	 * @return String token or NULL (if token doesn't exist)
	 */
	private Optional<String> extractTokenFromRequest(HttpServletRequest request) {
		var token = request.getHeader("Authorization"); // we get header Authorization from request (or null if there is
														// no such header)
		if (StringUtils.hasText(token) && token.startsWith("Bearer ")) {
			// if there is token variable with length > 0 && if token starts with "Bearer "
			// we return token. Token got from header usually looks like "Bearer
			// r21uu4tu293ut.0089u289u3t89.ur234u..." and we need this random part - so we
			// use substring() method
			return Optional.of(token.substring(7));
		}
		return Optional.empty();
	}

}
