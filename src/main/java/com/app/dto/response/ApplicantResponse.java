package com.app.dto.response;

import java.time.LocalDateTime;
import java.util.Set;

import com.app.enums.ApplicationStatus;

//applicationId | studentName | studentEmail | branch
//cgpa | backlogs | skills | status | appliedAt
public record ApplicantResponse(Long applicationId, String StudentName, String studentEmail, String branch, double cgpa,
		int backlogs, Set<String> skills, ApplicationStatus status, LocalDateTime appliedAt) {

}
