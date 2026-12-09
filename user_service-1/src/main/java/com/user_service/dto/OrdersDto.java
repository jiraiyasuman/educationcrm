package com.user_service.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotEmpty;

public record OrdersDto(
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") BigDecimal courseAmount,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String userEmail,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space")LocalDateTime dateOfPurchase,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space")String paymentId,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String orderId,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") LocalDateTime createdAt,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") LocalDateTime updatedAt,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space")String createdBy,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String updatedBy,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space")Long version
		) {
}
