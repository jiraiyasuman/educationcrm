package com.admin_service.entity;

import jakarta.validation.constraints.NotEmpty;

public record BanRequest(
		
		@NotEmpty Boolean banned
		) {

}
