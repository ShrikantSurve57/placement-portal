package com.app.dto.request;

import com.app.enums.ApplicationStatus;

import jakarta.validation.constraints.NotNull;

public record StatusUpdateRequest(@NotNull ApplicationStatus status) {

}
