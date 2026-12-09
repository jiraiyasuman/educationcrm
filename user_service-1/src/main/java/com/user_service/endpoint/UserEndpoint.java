package com.user_service.endpoint;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.user_service.dto.UserLoginRequest;
import com.user_service.dto.UserLoginResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name="USER-SERVICE",description = "All the USER-SERVICE requests")
@RequestMapping("/api/v1/user-service/")
@RestController
public interface UserEndpoint {

	@Operation(summary = "Registers new Users",tags = {"New User Registration"}, description = "Registration of new User")
	@PostMapping("/register")
	public ResponseEntity<UserLoginResponse> register(@Valid @RequestBody UserLoginRequest userLoginRequest);
	@PostMapping("/login")
	public ResponseEntity<UserLoginResponse> login(@Valid @RequestBody UserLoginRequest request);
	@GetMapping("/verify")
	public ResponseEntity<Void> verify(@RequestParam("code") String code);
	@GetMapping("/me")
	@PreAuthorize("hasAuthority('TOKEN_USER') and hasAnyRole('USER','ADMIN')")
	public ResponseEntity<UserLoginResponse> profile(@AuthenticationPrincipal Jwt jwt)throws Exception;
}
