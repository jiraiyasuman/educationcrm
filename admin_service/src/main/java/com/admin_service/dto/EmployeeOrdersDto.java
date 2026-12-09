package com.admin_service.dto;

import jakarta.validation.constraints.NotEmpty;

public record EmployeeOrdersDto(
		
		@NotEmpty(message = "The parameter cannot be null/blank/empty")  String orderId,
		@NotEmpty(message = "The parameter cannot be null/blank/empty") String employeeEmail,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String createdAt,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String createdBy,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String updatedAt,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String updatedBy,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") Long version
		) {

}
