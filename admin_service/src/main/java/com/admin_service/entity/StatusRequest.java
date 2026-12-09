package com.admin_service.entity;

import jakarta.validation.constraints.NotEmpty;

public record StatusRequest(
		@NotEmpty AdminStatus status
		) {

}
