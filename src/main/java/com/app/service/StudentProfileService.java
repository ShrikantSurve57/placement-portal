package com.app.service;

import java.util.HashSet;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.app.dto.request.StudentProfileRequest;
import com.app.dto.response.StudentProfileResponse;
import com.app.entity.StudentProfile;
import com.app.repository.StudentProfileRepository;
import com.app.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentProfileService {
	private final StudentProfileRepository profileRepository;
	private final UserRepository userRepository;

	// Transactional: keeps the session open so lazy skills can be read
	@Transactional(readOnly = true)
	public StudentProfileResponse get(String email) {
		return profileRepository.findByUserEmail(email).map(this::toResponse)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
	}

	// upsert: create the first time, update after that
	@Transactional
	public StudentProfileResponse save(String email, StudentProfileRequest req) {
		StudentProfile profile = profileRepository.findByUserEmail(email)
				.orElseGet(
						() -> StudentProfile.builder()
								.user(userRepository.findByEmail(email)
										.orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED)))
								.build());
		profile.setBranch(req.branch());
		profile.setCgpa(req.cgpa());
		profile.setBacklogs(req.backlogs());
		profile.getSkills().clear();
		profile.getSkills().addAll(req.skills());

		return toResponse(profileRepository.save(profile));
	}

	private StudentProfileResponse toResponse(StudentProfile p) {
		return new StudentProfileResponse(p.getUser().getName(), p.getUser().getEmail(), p.getBranch(), p.getCgpa(),
				p.getBacklogs(), new HashSet<>(p.getSkills()));
	}
}
