package com.admin_service.entity;

import jakarta.validation.constraints.NotBlank;

public record EmployeeUpdate(@NotBlank String name,@NotBlank String phoneNumber,@NotBlank String city) {}
