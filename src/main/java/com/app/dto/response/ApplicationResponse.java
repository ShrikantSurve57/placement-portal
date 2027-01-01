package com.app.dto.response;

import java.time.LocalDateTime;

import com.app.enums.ApplicationStatus;

//id | jobId | jobTitle | companyName | status | appliedAt
public record ApplicationResponse(Long id, Long jobId, String jobTitle, String companyName, ApplicationStatus status,
		LocalDateTime appliedAt) {

}
