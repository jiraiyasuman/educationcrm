package com.user_service.endpoint;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user_service.entity.Orders;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="Order", description = "Order controller")
@RestController
@RequestMapping("/api/v1/user-service/")
public interface OrderEndpoint {
	@Operation(summary = "get orders",tags = {"Notes"},description = "Get Orders")
	public ResponseEntity<List<Orders>> myOrders(@AuthenticationPrincipal Jwt jwt);
}
