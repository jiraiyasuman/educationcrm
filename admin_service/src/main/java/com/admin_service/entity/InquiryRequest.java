package com.admin_service.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record InquiryRequest(@NotBlank @Pattern(regexp="[0-9]{10}") String phoneNumber,
        @NotBlank String name,@NotBlank String interestedCourse,@NotBlank String discussion,
        @NotBlank String inquiryType,String callType,@NotNull Status status,@NotBlank @Email String empEmail) {}
