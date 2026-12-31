package com.app.dto.request;

import java.util.Set;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

//Double/Integer: a missing field fails validation instead of becoming 0
public record StudentProfileRequest(@NotBlank String branch,
		@NotNull @DecimalMin("0.0") @DecimalMax("10.0") Double cgpa, @NotNull @Min(0) Integer backlogs,
		@NotNull Set<@NotBlank String> skills) {

}
