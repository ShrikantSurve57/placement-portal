package com.app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.response.ApplicationResponse;
import com.app.service.ApplicationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/student")
public class StudentApplicationController {
	private final ApplicationService applicationService;

	@PostMapping("/jobs/{jobId}/apply")
	@ResponseStatus(HttpStatus.CREATED)
	public ApplicationResponse apply(Authentication auth, @PathVariable("jobId") Long jobId) {
		return applicationService.apply(auth.getName(), jobId);
	}

	@GetMapping("/applications")
	public List<ApplicationResponse> mine(Authentication auth) {
		return applicationService.myApplications(auth.getName());
	}
}
