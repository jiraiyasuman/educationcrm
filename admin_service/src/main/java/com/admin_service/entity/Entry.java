package com.admin_service.entity;

import com.fasterxml.jackson.databind.JsonNode;

public record Entry(
		long freshUntil, JsonNode value
		) {

}
