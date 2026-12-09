package com.admin_service.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotEmpty;

public record CourseDto(
		 @NotEmpty(message = "The parameter cannot be blank/null/empty") String name,
		 @NotEmpty(message = "The parameter cannot be blank/empty/null") String description,
		 @NotEmpty(message = "The parameter cannot be blank/empty/null") BigDecimal originalPrice,
		 @NotEmpty(message = "The parameter cannot be blank/empty/null")  BigDecimal discountedPrice,
		 @NotEmpty(message = "The parameter cannot be blank/not empty/null")  String imageUrl,
		 @NotEmpty(message = "The parameter cannot be empty/null/blank-space") String createdAt,
			@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String createdBy,
			@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String updatedAt,
			@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String updatedBy,
			@NotEmpty(message = "The parameter cannot be empty/null/blank-space") Long version
		) {

}
