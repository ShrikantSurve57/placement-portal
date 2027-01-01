package com.app.service;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.app.dto.request.JobRequest;
import com.app.dto.response.JobResponse;
import com.app.entity.Company;
import com.app.entity.Job;
import com.app.repository.CompanyRepository;
import com.app.repository.JobRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobService {

	private final JobRepository jobRepository;
	private final CompanyRepository companyRepository;

	@Transactional
	public JobResponse post(String emial, JobRequest req) {
		Company company = companyOf(emial);

		if (!company.isApproved()) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Company is not approved yet");
		}
		Job job = Job.builder().company(company).title(req.title()).description(req.description())
				.packageLpa(req.packageLpa()).minCgpa(req.minCgpa()).maxBacklogs(req.maxBacklogs())
				.lastDate(req.lastDate()).eligibleBranches(new HashSet<>(req.eligibleBranches())).build();
		return toResponse(jobRepository.save(job));
	}

	@Transactional(readOnly = true)
	public List<JobResponse> myJobs(String email) {
		return jobRepository.findByCompanyApprovedTrueAndLastDateGreaterThanEqual(LocalDate.now()).stream()
				.map(this::toResponse).toList();
	}

	@Transactional(readOnly = true)
	public List<JobResponse> openJobs() {
		return jobRepository.findByCompanyApprovedTrueAndLastDateGreaterThanEqual(LocalDate.now()).stream()
				.map(this::toResponse).toList();
	}

	private Company companyOf(String email) {
		return companyRepository.findByRecruiterEmail(email).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Create your company profile first"));
	}

	private JobResponse toResponse(Job j) {
		return new JobResponse(j.getId(), j.getCompany().getName(), j.getTitle(), j.getDescription(), j.getPackageLpa(),
				j.getMinCgpa(), j.getMaxBacklogs(), j.getLastDate(), new HashSet<>(j.getEligibleBranches()));
	}
}
