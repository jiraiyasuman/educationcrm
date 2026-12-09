package com.user_service.endpoint;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/user-service")
public interface AuthEndpoint {
	@PostMapping("/logout")
	@PreAuthorize("hasAuthority('TOKEN_USER')")
	public ResponseEntity<Void> logout(@AuthenticationPrincipal Jwt jwt)throws Exception;

}
