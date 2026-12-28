package com.app.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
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
public class StudentProfile extends BaseEntity {
	// user | branch | cgpa | backlogs | resumePath | skills
	// one student can have only one user profile so that create one to one relation
	@OneToOne(optional = false)  //One student login has one profile
	@JoinColumn(name = "user_id", unique = true)
	private User user;

	private String branch;
	private double cgpa;
	private int backlogs;
	private String resumePath;
	@ElementCollection
	@Builder.Default
	private Set<String> skills = new HashSet<>(); //One student has many skills
}
