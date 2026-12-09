package com.admin_service.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AssignmentRequest(@NotBlank String orderId,@NotBlank @Email String employeeEmail) {}
