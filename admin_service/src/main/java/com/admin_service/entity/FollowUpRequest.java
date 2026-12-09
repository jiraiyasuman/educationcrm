package com.admin_service.entity;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record FollowUpRequest(@NotBlank @Pattern(regexp="[0-9]{10}") String phoneNumber,
        @NotBlank @Email String employeeEmail,@NotNull LocalDateTime followUpDate) {}
