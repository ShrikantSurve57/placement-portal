package com.app.entity;

import jakarta.persistence.Column;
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
public class Company extends BaseEntity {
	// recruiter | name | website | approved
	@OneToOne(optional = false) //One recruiter login manages one company
	@JoinColumn(name = "recruiter_id", unique = true)
	private User recruiter;

	@Column(nullable = false)
	private String name;
	private String website;
	private boolean approved;
}
