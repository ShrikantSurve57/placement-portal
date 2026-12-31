package com.app.dto.request;

import jakarta.validation.constraints.NotBlank;

// no "approved" field : a recruiter must not approve their own company
public record CompanyRequest(@NotBlank String name, String website) {

}
