package com.app.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.request.StudentProfileRequest;
import com.app.dto.response.StudentProfileResponse;
import com.app.service.StudentProfileService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/student/profile")
@RequiredArgsConstructor
public class StudentProfileController {
	private final StudentProfileService profileService;

	// identity comes from the token , never from the url or body
	@GetMapping
	public StudentProfileResponse get(Authentication auth) {
		return profileService.get(auth.getName());

	}

	@PutMapping
	public StudentProfileResponse save(Authentication auth, @Valid @RequestBody StudentProfileRequest req) {
		return profileService.save(auth.getName(), req);
	}
}
