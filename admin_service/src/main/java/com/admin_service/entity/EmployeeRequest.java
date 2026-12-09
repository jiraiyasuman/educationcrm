package com.admin_service.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EmployeeRequest(@NotBlank String name,@NotBlank @Email String email,
        @NotBlank String phoneNumber,@NotBlank String city,@NotBlank @Size(min=8,max=72) String password) {}
