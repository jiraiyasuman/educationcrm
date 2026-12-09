package com.user_service.endpoint;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.user_service.dto.UserLoginResponse;

@RequestMapping("/api/v1/user-service/internal")
@RestController
@PreAuthorize("hasRole('SERVICE_ADMIN')")
public interface CustomerEndpoint {

	@GetMapping("/customers")
	public ResponseEntity<Page<UserLoginResponse>> list(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size
			)throws Exception;
	@GetMapping("/customers/details")
	public ResponseEntity<UserLoginResponse> details(@RequestParam String email)throws Exception;
	@PatchMapping("/customers/ban-status")
	public ResponseEntity<UserLoginResponse> ban(@RequestParam String email,@RequestParam boolean banned)throws Exception;
}
