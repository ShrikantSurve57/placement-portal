package com.app.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.request.StatusUpdateRequest;
import com.app.dto.response.ApplicantResponse;
import com.app.service.ApplicationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/recruiter")
public class RecruiterApplicationController {
	private final ApplicationService applicationService;

	// list applicants of one job
	@GetMapping("/jobs/{jobId}/applicants")
	public List<ApplicantResponse> applicant(Authentication auth, @PathVariable("jobId") Long jobId) {
		return applicationService.applicants(auth.getName(), jobId);
	}

	// move one application to the next status
	@PatchMapping("/applications/{id}/status")
	public ApplicantResponse updateStatus(Authentication auth, @PathVariable("id") Long id,
			@Valid @RequestBody StatusUpdateRequest req) {
		return applicationService.updateStatus(auth.getName(), id, req.status());
	}
}
