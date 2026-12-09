package com.user_service.endpoint;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.user_service.entity.Feedback;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
@Tag(name = "InternalFeedback",description = "Internal Feedback")
@RestController
@RequestMapping("/api/v1/user-service")
public interface InternalFeedbackEndpoint {

	@Operation(summary = "Get list",tags = {"Notes"},description = "Get List")
	@GetMapping
	public ResponseEntity<Page<Feedback>> list(@RequestParam(defaultValue = "0")int page,
			@RequestParam(defaultValue = "4")int size
			)throws Exception;
	@GetMapping("/{id}")
	@Operation(summary = "Get details by id", tags = {"Notes"},description = "Get details by id")
	public ResponseEntity<Feedback> details(@PathVariable Long id)throws Exception;
	
	@PatchMapping("/{id}/status")
	@Operation(summary = "Update feedback",tags = {"Notes"},description = "Update Status by id")
	public ResponseEntity<Void> update(@PathVariable Long id,@RequestBody String state)throws Exception;
		
}
