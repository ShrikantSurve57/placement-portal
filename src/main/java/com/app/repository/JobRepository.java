package com.app.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.Job;

//JobRepository.java
public interface JobRepository extends JpaRepository<Job, Long> {

	// One company has many jobs (@ManyToOne on Job).
	List<Job> findByCompanyId(Long companyId);

	// WHERE last_date >= ? Pass LocalDate.now() to get jobs still open.
	List<Job> findByLastDateGreaterThanEqual(LocalDate date);
	
	//open jobs of approved companies only
	List<Job> findByCompanyApprovedTrueAndLastDateGreaterThanEqual(LocalDate date);
	
}