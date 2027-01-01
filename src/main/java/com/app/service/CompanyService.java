package com.app.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.app.dto.request.CompanyRequest;
import com.app.dto.response.CompanyResponse;
import com.app.entity.Company;
import com.app.repository.CompanyRepository;
import com.app.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CompanyService {

	private final CompanyRepository companyRepository;
	private final UserRepository userRepository;

	public CompanyResponse get(String email) {
		return companyRepository.findByRecruiterEmail(email).map(this::toResponse)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
	}

	// upsert: create the first time, update after that
	@Transactional
	public CompanyResponse save(String email, CompanyRequest req) {
		Company company = companyRepository.findByRecruiterEmail(email)
				.orElseGet(
						() -> Company.builder()
								.recruiter(userRepository.findByEmail(email)
										.orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED)))
								.build());
		// a renamed company has to be approved again
		if (!req.name().equals(company.getName())) {
			company.setApproved(false);
		}
		company.setName(req.name());
		company.setWebsite(req.website());
		return toResponse(companyRepository.save(company));
	}

	public List<CompanyResponse> pending() {
		return companyRepository.findByApprovedFalse().stream().map(this::toResponse).toList();
	}

	@Transactional
	public CompanyResponse approved(Long id) {
		Company company = companyRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
		company.setApproved(true);
		return toResponse(company);
	}

	// one helping method for returning response through out this method
	private CompanyResponse toResponse(Company c) {
		return new CompanyResponse(c.getId(), c.getName(), c.getWebsite(), c.isApproved(), c.getRecruiter().getEmail());
	}

}
