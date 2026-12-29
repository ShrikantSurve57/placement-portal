package com.app.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
public class MeController {

	@GetMapping("/api/me")
	public String me(Authentication auth) {
		return auth.getName() + " " + auth.getAuthorities();
	}
}