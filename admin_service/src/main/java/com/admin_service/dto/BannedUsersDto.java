package com.admin_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public record BannedUsersDto(
		@NotEmpty(message="The parameter cannot be null/empty/blank") String name,
		@NotEmpty(message = "The parameter cannot be null/empty/blank") @Email String email,
		@NotEmpty(message="The parameter cannot be null/empty/blank") String password,
		@NotEmpty(message="The parameter cannot be null/empty/blank") String phoneNumber,
		@NotEmpty(message="The parameter cannot be null/empty/blank") String city,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String createdAt,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String createdBy,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String updatedAt,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String updatedBy,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") Long version
		
		) {

}
