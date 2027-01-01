package com.app.dto.request;

import java.time.LocalDate;
import java.util.Set;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

//no companyId: the company comes from the logged-in recruiter
public record JobRequest(@NotBlank String title, @Size(max = 2000) String description,
		@NotNull @Positive Double packageLpa, @NotNull @DecimalMin("0.0") @DecimalMax("10.0") Double minCgpa,
		@NotNull @Min(0) Integer maxBacklogs, @NotNull @FutureOrPresent LocalDate lastDate,
		@NotEmpty Set<@NotBlank String> eligibleBranches) {

}
