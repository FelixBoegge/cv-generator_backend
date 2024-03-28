package com.fdmgroup.CVGenerator.security;

import java.util.Arrays;

import com.fdmgroup.CVGenerator.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfiguration;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import lombok.RequiredArgsConstructor;

/**
 * Configuration of Spring Security. In WebSecurityConfig you can define:
 * <ul>
 * <li>which endpoints (methods in controllers) are permitted to which users
 * (e.g. only ADMIN user can access /api/v1/user endpoint),</li>
 * <li>form of authentication (e.g. default Spring Security login form),</li>
 * <li>sending headers, accepting redirections, using data from different
 * domains and other.</li>
 * </ul>
 * <p>
 * If you add Spring Security in pom file it is enabled by default. Every pages
 * or endpoints are restricted. Pages redirect to Pring Security Login Page by
 * default. To change default rules you need to add method
 *
 * @param object of class JwtAuthenticationFilter
 * @param object of class CustomUserDetailsService
 * @Bean public SecurityFilterChain applicationSecurity(HttpSecurity http){}
 */
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class WebSecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final CustomUserDetailsService customUserDetailsService;
    private final AlternativeUserDetailService alternativeUserDetailService;
    private final UserService userService;

    /**
     * Method authenticates user and changes default rules of Spring Security.
     * Method defines:
     * <ul>
     * <li> which endpoints (methods in controllers) are permitted to which users (e.g. only ADMIN user can access /api/v1/user endpoint), </li>
     * <li> form of authentication (e.g. default Spring Security login form), </li>
     * <li> sending headers, accepting redirections, using data from different domains and other. </li>
     * </ul>
     *
     * @param object of class HttpSecurity
     * @throws Exception
     * @return object of class HttpSecurity.builder
     */
//	@Bean
//	@Order(1)
//	public SecurityFilterChain filterChain(HttpSecurity http, CustomAuthenticationFilter customAuthenticationFilter,
//			CustomAuthorizationFilter customAuthorizationFilter, HandlerMappingIntrospector introspector,
//			CorsConfigurationSource corsConfigurationSource) throws Exception {
//		// zusammenspiel mit h2 console
//		// https://stackoverflow.com/questions/77024398/spring-h2db-web-console-this-method-cannot-decide-whether-these-patterns-are
//		 MvcRequestMatcher.Builder mvcMatcherBuilder = new MvcRequestMatcher.Builder(introspector);
//		 http.csrf(csrfConfigurer -> csrfConfigurer.ignoringRequestMatchers(mvcMatcherBuilder.pattern(API_URL_PATTERN)
//				 /*,PathRequest.toH2Console()*/));
<<<<<<< HEAD
	
	
	@Bean
	SecurityFilterChain applicationSecurity(HttpSecurity http) throws Exception {
		
		// before anything happen jwtAuthenticationFilter retrieves token from HTTP request header andauthenticates UserPrincipal
		http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);	
		
		// user is already authenticated by jwtAuthenticationFilter, and application knows it's role
		http
			.headers(headersConfigurer -> headersConfigurer.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin))
			.cors(httpSecurityCorsConfigurer -> httpSecurityCorsConfigurer.configurationSource(corsConfigurationSource()))
			.csrf(AbstractHttpConfigurer::disable)							//only for tutorial
			.sessionManagement(s -> s.sessionCreationPolicy(
					SessionCreationPolicy.STATELESS))
			.formLogin(AbstractHttpConfigurer::disable)						//it disables spring security login form
			.securityMatcher("/**")											//it makes this configuration work on whole application
			.authorizeHttpRequests((authorize) -> authorize
					
//				.requestMatchers(
//						"/api/v1/swagger-ui/**",
//						"/api/v1/swagger-ui.html",
//						"/api/v1/\"/v2/api-docs/**",
//						"/api/v1/swagger-resources/**"
//						).permitAll()
				
				// swagger 2
//				.requestMatchers(AntPathRequestMatcher
//						.antMatcher(
//								"/api/v1/swagger-ui/**")).permitAll()
//				.requestMatchers(AntPathRequestMatcher
//						.antMatcher("/api/v1/swagger-ui.html")).permitAll()
//				.requestMatchers(AntPathRequestMatcher
//						.antMatcher("/api/v1/\"/v2/api-docs/**")).permitAll()
//				.requestMatchers(AntPathRequestMatcher
//						.antMatcher("/api/v1/swagger-resources/**")).permitAll()
						
				
				//Login/ Registration enpoints_________________________________________________________________________
				//auth/login endpoint in AuthController is accessible for all
				.requestMatchers(AntPathRequestMatcher
						.antMatcher("/api/v1/auth/login")).permitAll()
				//register endpoint in UserController is accessible for all
				.requestMatchers(AntPathRequestMatcher
						.antMatcher(HttpMethod.POST, "/api/v1/user/register")).permitAll()

				
				//CVTemplate endpoints_________________________________________________________________________________
				// GET all cv-templates is only accessible by admins
				.requestMatchers(AntPathRequestMatcher
						.antMatcher(HttpMethod.GET, "/api/v1/cv-template")).hasRole("ADMIN")
				// GET your own CVs is only accessible by consultants
				.requestMatchers(AntPathRequestMatcher
						.antMatcher("/api/v1/your-cvs")).hasRole("CONSULTANT")
				//save CV only accessible for consultants
				.requestMatchers(AntPathRequestMatcher
						.antMatcher("/api/v1/cv-template/save")).hasRole("CONSULTANT")
				//generate CV only accessible for consultants
				.requestMatchers(AntPathRequestMatcher
						.antMatcher("/api/v1/cv-template/generate")).hasRole("CONSULTANT")
			
				//User endpoints_______________________________________________________________________________________
				//GET all users is only accessible by admins
=======
    @Bean
    SecurityFilterChain applicationSecurity(HttpSecurity http) throws Exception {

        // before anything happen jwtAuthenticationFilter retrieves token from HTTP request header andauthenticates UserPrincipal
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        // user is already authenticated by jwtAuthenticationFilter, and application knows it's role
        http
                .headers(headersConfigurer -> headersConfigurer.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin))
//			.headers(AbstractHttpConfigurer::disable)						//without this browser won't show h2 database
//			.cors(AbstractHttpConfigurer::disable)
                .cors(httpSecurityCorsConfigurer -> httpSecurityCorsConfigurer.configurationSource(corsConfigurationSource()))
                .csrf(AbstractHttpConfigurer::disable)                            //only for tutorial
                .sessionManagement(s -> s.sessionCreationPolicy(
                        SessionCreationPolicy.STATELESS))
                .formLogin(AbstractHttpConfigurer::disable)                        //it disables spring security login form
                .securityMatcher("/**")                                            //it makes this configuration work on whole application
                .authorizeHttpRequests(registry -> registry

                                //Login/ Registration enpoints_________________________________________________________________________
                                //auth/login endpoint in AuthController is accessible for all
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/auth/login")).permitAll()
                                //register endpoint in UserController is accessible for all
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher(HttpMethod.POST, "/api/v1/user/register")).permitAll()


                                //Min-max-number-input endpoints_______________________________________________________________________
                                //min-max-number-input GET endpoint in MinMaxNumberInputController is accessible for all
//				.requestMatchers(AntPathRequestMatcher
//						.antMatcher(HttpMethod.GET, "/api/v1/min-max-number-input")).permitAll()
                                //min-max-number-input endpoint in MinMaxNumberInputController is accessible for all
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/min-max-number-input/**")).permitAll()
                                //				//min-max-number-input all but GET endpoint in MinMaxNumberInputController are accessible only for admins
//				.requestMatchers(AntPathRequestMatcher
//						.antMatcher(HttpMethod.POST, "/api/v1/min-max-number-input")).hasRole("ADMIN")
//				.requestMatchers(AntPathRequestMatcher
//						.antMatcher(HttpMethod.PUT, "/api/v1/min-max-number-input")).hasRole("ADMIN")
//				.requestMatchers(AntPathRequestMatcher
//						.antMatcher(HttpMethod.DELETE, "/api/v1/min-max-number-input")).hasRole("ADMIN")

                                //Stream-specifics endpoints___________________________________________________________________________
                                //stream-specifics GET endpoint in StreamSpecificsController is accessible for all
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher(HttpMethod.GET, "/api/v1/stream-specifics/**")).permitAll()
                                //stream-specifics all but gET endpoint in StreamSpecificsController are accessible only for admins
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher(HttpMethod.POST, "/api/v1/stream-specifics")).hasRole("ADMIN")
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher(HttpMethod.DELETE, "/api/v1/stream-specifics/**")).hasRole("ADMIN")
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher(HttpMethod.PUT, "/api/v1/stream-specifics(**")).hasRole("ADMIN")

                                //CVTemplate endpoints_________________________________________________________________________________
                                // GET all cv-templates is only accessible by admins
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher(HttpMethod.GET, "/api/v1/cv-template")).hasRole("ADMIN")
                                // GET your own CVs is only accessible by consultants
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/your-cvs")).hasRole("CONSULTANT")
                                //save CV only accessible for consultants
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/cv-template/save")).hasRole("CONSULTANT")
                                //generate CV only accessible for consultants
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/cv-template/generate")).hasRole("CONSULTANT")
                                // PUT CV by id and with token is only accessible by consultants
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher(HttpMethod.PUT, "/api/v1/cv-template/**")).hasRole("CONSULTANT")
                                // DELETE CV by id and with token is only accessible by consultants
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher(HttpMethod.DELETE, "/api/v1/cv-template/**")).hasRole("CONSULTANT")

                                //User endpoints_______________________________________________________________________________________
                                //GET all users is only accessible by admins
>>>>>>> 485cd7a0e0a7ccacb0bbd9c747238895304f6bfc
//				.requestMatchers(AntPathRequestMatcher
//						.antMatcher("/api/v1/user")).hasRole("ADMIN")
                                //GET user by name is only accessible by admins
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/user/name/**")).hasRole("ADMIN")
                                //GET user by role is only accessible by admins
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/user/role/**")).hasRole("ADMIN")
                                //GET user by email is only accessible by admins
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/user/email/**")).hasRole("ADMIN")
                                //allow patch request to "/you" for authenticated users
                                //.requestMatchers(AntPathRequestMatcher
                                //		.antMatcher(HttpMethod.PATCH,"/api/v1/user/you")).permitAll()//.authenticated()

                                //Test
                                //test/admin endpoint in TestController is accessible for ADMIN only
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/test/admin")).hasRole("ADMIN")


                                //location is accessible for all
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/location")).permitAll()
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/location/**")).permitAll()

                                //stream is accessible for all
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/stream")).permitAll()
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/stream/**")).permitAll()

                                //security questions are accessible for all
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/user/questions")).permitAll()
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/user/questionsId")).permitAll()
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/user/questions/get")).permitAll()
                                .requestMatchers(AntPathRequestMatcher
                                        .antMatcher("/api/v1/user/securityQuestion/**")).permitAll()
                                //anything else requires authentication (any role)
                                .anyRequest().authenticated()
                );
        return http.build();
    }

    /**
     * Method creates password encoder. Passwords stored in database are hashed
     * (encrypted), so to login we have to hash passed password with the same
     * algorithm to compare it with the one in database
     *
     * @return object of class BCryptPasswordEncoder()
     */
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Method authenticates user when login
     *
     * @param object of class HttpSecurity
     * @return object of class AuthenticationManagerBuilder
     * @throws Exception
     */
    @Bean
    AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        var builder = http.getSharedObject(AuthenticationManagerBuilder.class);
        builder
                .userDetailsService(customUserDetailsService)
                .passwordEncoder(passwordEncoder());
        builder
                .authenticationProvider(new CustomAuthProvider(userService))
                .userDetailsService(alternativeUserDetailService)
                .passwordEncoder(passwordEncoder());
        return builder.build();
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowCredentials(true);
        configuration.setAllowedOrigins(Arrays.asList("http://localhost:3000", "http://localhost:8088"));//8088 is used by postman. can be removed later
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList(
                "Access-Control-Allow-Headers",
                "Access-Control-Allow-Origin",
                "Access-Control-Request-Method",
                "Access-Control-Request-Headers",
                "Origin",
                "Cache-Control",
                "Content-Type",
                "Authorization",
                "Accept",
                "X-Requested-With"));
        configuration.setExposedHeaders(Arrays.asList(
                "Origin",
                "Content-Type",
                "Accept",
                "Access-Control-Allow-Origin",
                "Access-Control-Allow-Headers",
                "Access-Control-Allow-Credentials"));
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

}
