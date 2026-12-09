package com.admin_service.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ReadRequest(@NotBlank @Pattern(regexp="read|unread") String status) {}
