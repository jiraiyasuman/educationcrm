package com.user_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record CustomerView(
		@NotEmpty(message = "The parameter should not be null/empty/not-blank") Long id,
		@NotEmpty(message = "The parameter should not be null/empty/not-blank") String name,
		@NotEmpty(message = "The parameter should not be null/empty/not-blank") @Email(message="The email should be in a proper format") String email,
		@NotEmpty(message = "The parameter should not be null/empty/not-blank") @Size(max = 15) String phoneno,
        @NotEmpty(message = "The parameter should not be null/empty/not-blank") String city,
        @NotEmpty(message = "The parameter cannot be empty/null/blank-space") String createdAt,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String createdBy,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String updatedAt,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String updatedBy,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") Long version
		) {}
