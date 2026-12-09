package com.admin_service.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotEmpty;

public record FollowUpsDto(
		@NotEmpty(message = "The parameter cannot be null/blank/empty") String phoneNumber,
		@NotEmpty(message = "The parameter cannot be null/blank/empty")  LocalDateTime followUpDate,
		@NotEmpty(message = "The parameter cannot be null/blank/empty")  String employeeEmail,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String createdAt,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String createdBy,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String updatedAt,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String updatedBy,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") Long version
		) {
}
