package com.user_service.endpoint;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.user_service.entity.Orders;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1/user-service")
@Tag(name="InternalOrder",description = "All the Internal Order Endpoint")
public interface InternalOrderEndpoint {

	@GetMapping
	@Operation(summary = "Get all order list",tags = {"Notes"},description = "Get orders")
	public ResponseEntity<List<Orders>> orders(@RequestParam String email);
	
	@PostMapping
	@Operation(summary = "Create orders",tags = {"Notes"},description = "Insert Orders")
	public ResponseEntity<Void> create(@Valid @RequestBody Orders order);
	
}
