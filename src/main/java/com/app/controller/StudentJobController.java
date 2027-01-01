package com.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.response.JobResponse;
import com.app.service.JobService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/student/jobs")
public class StudentJobController {
	private final JobService jobService;

	@GetMapping
	public List<JobResponse> open() {
		return jobService.openJobs();
	}
}
