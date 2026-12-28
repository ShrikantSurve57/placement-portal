package com.app.entity;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job extends BaseEntity {
	// company | title | description | packageLpa | minCgpa | maxBacklogs | lastDate
	// |eligibleBranches

	@ManyToOne(optional = false) // One company can post many jobs
	private Company company;
	@Column(nullable = false)
	private String title;
	@Column(length = 2000)
	private String description;
	private double packageLpa;
	private double minCgpa;
	private int maxBacklogs;
	private LocalDate lastDate;

	@ElementCollection
	@Builder.Default
	private Set<String> eligibleBranches = new HashSet<>(); // One job allows many branches
}
