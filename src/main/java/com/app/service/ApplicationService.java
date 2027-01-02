package com.app.service;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.app.dto.response.ApplicantResponse;
import com.app.dto.response.ApplicationResponse;
import com.app.entity.Application;
import com.app.entity.Job;
import com.app.entity.StudentProfile;
import com.app.enums.ApplicationStatus;
import com.app.repository.ApplicationRepository;
import com.app.repository.JobRepository;
import com.app.repository.StudentProfileRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApplicationService {
	private final ApplicationRepository applicationRepository;
	private final JobRepository jobRepository;
	private final StudentProfileRepository profileRepository;

	@Transactional
	public ApplicationResponse apply(String email, Long jobId) {
		StudentProfile student = profileOf(email);

		Job job = jobRepository.findById(jobId).filter(j -> j.getCompany().isApproved())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job not found"));
		checkEligibility(student, job);

		if (applicationRepository.existsByStudentIdAndJobId(student.getId(), jobId)) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Already applied");
		}

		Application application = Application.builder().student(student).job(job).build();

		return toResponse(applicationRepository.save(application));
	}

	@Transactional(readOnly = true)
	public List<ApplicationResponse> myApplications(String email) {
		return applicationRepository.findByStudentId(profileOf(email).getId()).stream().map(this::toResponse).toList();
	}

	private void checkEligibility(StudentProfile s, Job j) {
		if (j.getLastDate().isBefore(LocalDate.now())) {
			reject("Last date has passed");
		}
		if (s.getCgpa() < j.getMinCgpa()) {
			reject("CGPA is below the minimum");
		}
		if (s.getBacklogs() > j.getMaxBacklogs()) {
			reject("Too many backlogs");
		}
		if (j.getEligibleBranches().stream().noneMatch(b -> b.equalsIgnoreCase(s.getBranch()))) {
			reject("Your branch is not eligible");
		}
	}

	private void reject(String reason) {
		throw new ResponseStatusException(HttpStatus.BAD_REQUEST, reason);
	}

	private StudentProfile profileOf(String email) {
		return profileRepository.findByUserEmail(email).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Create your student profile first"));
	}

	private ApplicationResponse toResponse(Application a) {
		return new ApplicationResponse(a.getId(), a.getJob().getId(), a.getJob().getTitle(),
				a.getJob().getCompany().getName(), a.getStatus(), a.getAppliedAt());
	}

	@Transactional(readOnly = true)
	public List<ApplicantResponse> applicants(String email, Long jobId) {
		Job job = jobRepository.findById(jobId).filter(j -> ownedBy(j, email))
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job not found"));
		return applicationRepository.findByJobId(job.getId()).stream().map(this::toApplicant).toList();
	}

	public ApplicantResponse updateStatus(String email, Long applicationId, ApplicationStatus next) {
		Application application = applicationRepository.findById(applicationId).filter(a -> ownedBy(a.getJob(), email))
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Application not found"));
		if (!application.getStatus().canMoveTo(next)) {
			reject("Can not move from " + application.getStatus() + " to " + next);
		}
		application.setStatus(next); // dirty checking saves it on commit
		return toApplicant(application);
	}

	private boolean ownedBy(Job job, String email) {
		return job.getCompany().getRecruiter().getEmail().equals(email);
	}

	private ApplicantResponse toApplicant(Application a) {
		StudentProfile s = a.getStudent();
		// copy skills while the transaction is open (lazy collection)
		return new ApplicantResponse(a.getId(), s.getUser().getName(), s.getUser().getEmail(), s.getBranch(),
				s.getCgpa(), s.getBacklogs(), new HashSet<>(s.getSkills()), a.getStatus(), a.getAppliedAt());
	}

}
