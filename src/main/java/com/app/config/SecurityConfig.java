package com.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.app.util.JwtFilter;
import com.app.util.JwtUtil;

@Configuration // Concept : class that defines beans
public class SecurityConfig {

	@Bean // Concept : Spring manages this objects and injects it where needed.
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder(); // one-way , salted hashing
	}

	/*
	 * @Bean SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	 * http.csrf(csrf -> csrf.disable()).authorizeHttpRequests( auth ->
	 * auth.requestMatchers("/api/auth/**",
	 * "/error").permitAll().anyRequest().authenticated()); return http.build(); }
	 */
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http, JwtUtil jwtUtil) throws Exception {
		http.csrf(csrf -> csrf.disable())
				// stateless: no server session, every request carries the token
				.sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				// missing or bad token = 401
				.exceptionHandling(e -> e.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
				.authorizeHttpRequests(auth -> auth.requestMatchers("/api/auth/**", "/error").permitAll()
						.requestMatchers("/api/student/**").hasRole("STUDENT").requestMatchers("/api/recruiter/**")
						.hasRole("RECRUITER").requestMatchers("/api/admin/**").hasRole("ADMIN").anyRequest()
						.authenticated())
				.addFilterBefore(new JwtFilter(jwtUtil), UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}
}
