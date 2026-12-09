package com.user_service.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotEmpty;

public record FeedbackDto(
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String userEmail,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String userFeedBack,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") LocalDateTime dateOfFeedBack,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") LocalDateTime timeOfFeedBack,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String readStatus,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String createdAt,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String createdBy,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String updatedAt,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String updatedBy,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") Long version
		
		) {
}
