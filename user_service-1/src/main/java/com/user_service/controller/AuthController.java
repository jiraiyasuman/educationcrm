package com.user_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user_service.endpoint.AuthEndpoint;
import com.user_service.service.UserService;
@RestController
@RequestMapping("/api/v1/user-service")
public class AuthController implements AuthEndpoint{
	private final UserService userService;
	/**
	 * @param userService
	 */
	@Autowired
	public AuthController(UserService userService) {
		super();
		this.userService = userService;
	}
	@Override
	@PostMapping("/logout")
	@PreAuthorize("hasAuthority('TOKEN_USER')")
	public ResponseEntity<Void> logout(Jwt jwt) throws Exception {
		// TODO Auto-generated method stub
		userService.logout(jwt);
        return ResponseEntity.noContent().build();
	}

}
