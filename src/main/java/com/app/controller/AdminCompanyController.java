package com.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.response.CompanyResponse;
import com.app.service.CompanyService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin/companies")
@RequiredArgsConstructor
public class AdminCompanyController {
	private final CompanyService companyService;

	@GetMapping("/pending")
	public List<CompanyResponse> pending() {
		return companyService.pending();
	}

	@PatchMapping("/{id}/approve")
	public CompanyResponse approve(@PathVariable("id") Long id) {
		return companyService.approved(id);
	}
}
