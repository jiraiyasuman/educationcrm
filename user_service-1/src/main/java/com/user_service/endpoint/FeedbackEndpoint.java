package com.user_service.endpoint;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user_service.entity.Feedback;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
@Tag(name="Feedback")
@RestController
@RequestMapping("/api/v1/user-service")
public interface FeedbackEndpoint {
	
	@PostMapping("/feedback")
	@PreAuthorize("hasAuthority('TOKEN_USER') and hasRole('USER')")
	@Operation(summary = "Save Submit", tags = {"Notes"},description = "Save Feedback")
	public ResponseEntity<Void> submit(@Valid @RequestBody Feedback feedback)throws Exception;
}
