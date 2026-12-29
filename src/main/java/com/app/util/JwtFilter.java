package com.app.util;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

// Concept: a filter runs BEFORE the controller
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

	private final JwtUtil jwtUtil;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {

		String header = request.getHeader("Authorization"); // "Bearer <token>"
		if (header != null && header.startsWith("Bearer ")) {
			try {
				Claims claims = jwtUtil.parse(header.substring(7));
				var role = new SimpleGrantedAuthority("ROLE_" + claims.get("role", String.class));
				var auth = new UsernamePasswordAuthenticationToken(claims.getSubject(), null, List.of(role));
				SecurityContextHolder.getContext().setAuthentication(auth); // logged in
			} catch (JwtException e) {
				SecurityContextHolder.clearContext(); // bad token
			}
		}
		chain.doFilter(request, response); // always continue
	}
}
