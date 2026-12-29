package com.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.Application;

//ApplicationRepository.java
//Application links a student and a job, and also stores status and applied time.
public interface ApplicationRepository extends JpaRepository<Application, Long> {

	// "And" joins two conditions. Check this before saving, to stop double
	// applying.
	// The unique constraint on (student_id, job_id) is the database's backup check.
	boolean existsByStudentIdAndJobId(Long studentId, Long jobId);

	// studentId is the StudentProfile id, NOT the User id.
	List<Application> findByStudentId(Long studentId); // "my applications"

	List<Application> findByJobId(Long jobId); // recruiter sees applicants
}