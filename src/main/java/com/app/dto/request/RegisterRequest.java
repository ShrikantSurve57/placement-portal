package com.app.dto.request;

import com.app.enums.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
		@NotBlank String name,
		@NotBlank @Email String email,
		@NotBlank @Size(min = 8,max = 64) String password,
		@NotNull Role role) {

}
