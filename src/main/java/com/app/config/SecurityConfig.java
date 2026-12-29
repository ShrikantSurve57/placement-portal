package com.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // Concept : class that defines beans
public class SecurityConfig {

	@Bean // Concept : Spring manages this objects and injects it where needed.
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder(); // one-way , salted hashing
	}

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(
				auth -> auth.requestMatchers("/api/auth/**", "/error").permitAll().anyRequest().authenticated());
		return http.build();
	}
}
