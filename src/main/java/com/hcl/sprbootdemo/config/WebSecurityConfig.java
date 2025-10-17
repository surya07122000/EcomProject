package com.hcl.sprbootdemo.config;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.DefaultSecurityFilterChain;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.hcl.sprbootdemo.entity.AppRole;
import com.hcl.sprbootdemo.entity.Users;
import com.hcl.sprbootdemo.repository.UsersRepository;
import com.hcl.sprbootdemo.jwt.AuthEntryPointJwt;
import com.hcl.sprbootdemo.jwt.AuthTokenFilter;
import com.hcl.sprbootdemo.security.UserDetailsServiceImpl;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

	@Autowired
	UserDetailsServiceImpl userDetailsService;

	@Autowired
	private AuthEntryPointJwt unauthorizedHandler;

	@Bean
	public AuthTokenFilter authenticationJwtTokenFilter() {
		return new AuthTokenFilter();
	}

	@Bean
	public DaoAuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
		authProvider.setUserDetailsService(userDetailsService);
		authProvider.setPasswordEncoder(passwordEncoder());
		return authProvider;
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
		return authConfig.getAuthenticationManager();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable()).cors(cors -> {
		}).exceptionHandling(exception -> exception.authenticationEntryPoint(unauthorizedHandler))
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(auth -> 
				auth.requestMatchers("/api/auth/**").permitAll()
						.requestMatchers("/v3/api-docs/**").permitAll()
						.requestMatchers("/h2-console/**").permitAll()
//						.requestMatchers("/api/admin/**").hasRole("ADMIN") // This checks "ROLE_ADMIN" internally
						.requestMatchers("/api/public/**").permitAll()
						.requestMatchers("/swagger-ui/**").permitAll()
						.requestMatchers("/api/**").permitAll()
						.requestMatchers("/error").permitAll()
						.anyRequest().authenticated());

		http.authenticationProvider(authenticationProvider());
		http.addFilterBefore(authenticationJwtTokenFilter(), UsernamePasswordAuthenticationFilter.class);
		http.headers(headers -> headers.frameOptions(frameOptions -> frameOptions.sameOrigin()));

		return http.build();
	}

	@Bean
	public WebSecurityCustomizer webSecurityCustomizer() {
		return web -> web.ignoring().requestMatchers("/v2/api-docs", 
				"/configuration/ui", "/swagger-resources/**",
				"/configuration/security", "/swagger-ui.html", "/webjars/**");
	}
	
	@Bean
	public CommandLineRunner initDefaultAdmin(UsersRepository usersRepository, PasswordEncoder passwordEncoder) {
	    return args -> {
	        if (!usersRepository.existsByUserName("admin")) {
	            Users admin = new Users(
	                "admin",
	                "admin@example.com",
	                passwordEncoder.encode("adminPass")
	            );
	            
	            // Assign ADMIN role
	            Set<AppRole> roles = new HashSet<>();
	            roles.add(AppRole.ADMIN);
	            admin.setRoles(roles);

	            usersRepository.save(admin);
	            System.out.println("Default ADMIN user created: admin / adminPass");
	        } else {
	            System.out.println("Admin user already exists. Skipping creation.");
	        }
	    };
	}

}

/*
 * @Configuration
 * 
 * @EnableWebSecurity //@EnableMethodSecurity public class SecurityConfig {
 * 
 * @Autowired //private JWTFilter jwtFilter; private AuthTokenFilter
 * authTokenFilter;
 * 
 * @Autowired private UserDetailsServiceImpl userDetailsServiceImpl;
 * 
 * @Bean public SecurityFilterChain filterChain(HttpSecurity http) throws
 * Exception { http .csrf() .disable() .authorizeHttpRequests()
 * .requestMatchers(AppConstants.PUBLIC_URLS).permitAll()
 * .requestMatchers(AppConstants.USER_URLS).hasAnyAuthority("USER", "ADMIN")
 * .requestMatchers(AppConstants.ADMIN_URLS).hasAuthority("ADMIN") .anyRequest()
 * .authenticated() .and() .exceptionHandling().authenticationEntryPoint(
 * (request, response, authException) ->
 * response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized"))
 * .and().sessionManagement().sessionCreationPolicy(SessionCreationPolicy.
 * STATELESS);
 * 
 * http.addFilterBefore(authTokenFilter,
 * UsernamePasswordAuthenticationFilter.class);
 * 
 * http.authenticationProvider(daoAuthenticationProvider());
 * 
 * DefaultSecurityFilterChain defaultSecurityFilterChain = http.build();
 * 
 * return defaultSecurityFilterChain; }
 * 
 * @Bean public DaoAuthenticationProvider daoAuthenticationProvider() {
 * DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
 * 
 * provider.setUserDetailsService(userDetailsServiceImpl);
 * provider.setPasswordEncoder(passwordEncoder());
 * 
 * return provider; }
 * 
 * @Bean public PasswordEncoder passwordEncoder() { return new
 * BCryptPasswordEncoder(); }
 * 
 * @Bean public AuthenticationManager
 * authenticationManager(AuthenticationConfiguration configuration) throws
 * Exception { return configuration.getAuthenticationManager(); } }
 * 
 */