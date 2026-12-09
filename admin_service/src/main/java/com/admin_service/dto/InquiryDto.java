package com.admin_service.dto;

import java.time.LocalDateTime;

import com.admin_service.entity.Status;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public record InquiryDto(
		@NotEmpty(message = "The parameter cannot be null/empty/blank space") String phoneNumber,
		@NotEmpty(message = "The parameter cannot be null/empty/blank")@Email(message = "The email should be a valid email id")String email,
		@NotEmpty(message = "The parameter cannot be null/empty/blank")String interestedCourse,
		@NotEmpty(message = "The parameter cannot be null/empty/blank")String discussion,
		@NotEmpty(message = "The parameter cannot be null/empty.blank")String inquiryType,
		@NotEmpty(message = "The parameter cannot be null/empty/blank")String callType,
		@NotEmpty(message = "The parameter cannot be null/empty/blank")Status status,
		@NotEmpty(message = "The parameter cannot be null/empty/blank")String empEmail,
		@NotEmpty(message = "The parameter cannot be null/empty/blank")LocalDateTime dateOfEnquiry,
		@NotEmpty(message = "The parameter cannot be null/empty/blank")LocalDateTime timeOfEnquiry,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String createdAt,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String createdBy,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String updatedAt,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") String updatedBy,
		@NotEmpty(message = "The parameter cannot be empty/null/blank-space") Long version
		){}