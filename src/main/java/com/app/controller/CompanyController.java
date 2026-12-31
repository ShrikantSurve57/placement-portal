package com.app.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.request.CompanyRequest;
import com.app.dto.response.CompanyResponse;
import com.app.service.CompanyService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/recruiter/company")
@RequiredArgsConstructor
public class CompanyController {
	private final CompanyService companyService;

	@GetMapping
	public CompanyResponse get(Authentication auth) {
		return companyService.get(auth.getName());
	}

	@PutMapping
	public CompanyResponse save(Authentication auth, @Valid @RequestBody CompanyRequest req) {
		return companyService.save(auth.getName(), req);
	}
}
