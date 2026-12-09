package com.admin_service.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotEmpty;

public record AuditLogDto(
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String entityName,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String changedBy,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") LocalDateTime changeTime,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String detail
		) {
}
