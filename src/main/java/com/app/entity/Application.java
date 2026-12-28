package com.app.entity;

import java.time.LocalDateTime;

import com.app.enums.ApplicationStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "applications", uniqueConstraints = @UniqueConstraint(columnNames = { "student_id", "job_id" }))

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application extends BaseEntity {
	// student | job | status | appliedAt

	@ManyToOne(optional = false) //One student can apply many times
	@JoinColumn(name = "student_id")
	private StudentProfile student;

	@ManyToOne(optional = false)//One job can get many applications
	@JoinColumn(name = "job_id")
	private Job job;

	@Enumerated(EnumType.STRING)
	@Builder.Default
	private ApplicationStatus status = ApplicationStatus.APPLIED;

	@Builder.Default
	private LocalDateTime appliedAt = LocalDateTime.now();
}
