package com.app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.request.JobRequest;
import com.app.dto.response.JobResponse;
import com.app.service.JobService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/recruiter/jobs")
public class RecruiterJobController {

	private final JobService jobService;

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public JobResponse post(Authentication auth, @Valid @RequestBody JobRequest req) {
		return jobService.post(auth.getName(), req);
	}

	@GetMapping
	public List<JobResponse> myJobs(Authentication auth) {
		return jobService.myJobs(auth.getName());
	}
}
