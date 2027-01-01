package com.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {
	// add method to get recuriter by rec id from company
	Optional<Company> findByRecruiterId(Long recruiterId);

	// WHERE approved = false. "False" is a keyword, so no parameter is needed.
	// Many rows can match, so it returns a List (empty if none, never null).
	List<Company> findByApprovedFalse();

	// nested property : company.recruiter.email
	Optional<Company> findByRecruiterEmail(String email);
	
	
}
