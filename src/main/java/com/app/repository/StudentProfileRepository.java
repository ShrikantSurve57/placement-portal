package com.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.StudentProfile;

public interface StudentProfileRepository extends JpaRepository<StudentProfile, Long> {
	// add a method to find the user by their user id
	// added optional because handle the NPE...
	Optional<StudentProfile> findByUserId(Long userId);
}
