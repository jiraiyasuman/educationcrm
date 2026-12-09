package com.admin_service.endpoint;

import java.security.Principal;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.admin_service.entity.StatusRequest;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/admin-service/")
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public interface AdminEndpoint {

	@PatchMapping("accounts/{username}/status")
	public ResponseEntity<Void> status(@PathVariable("username") String username,
            @Valid @RequestBody StatusRequest request)throws Exception;
	
	@GetMapping("/me")
	public Map<String, String> me(Principal principal)throws Exception;
}
