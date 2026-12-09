package com.user_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user_service.dto.UserLoginRequest;
import com.user_service.dto.UserLoginResponse;
import com.user_service.endpoint.UserEndpoint;
import com.user_service.service.UserService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1/user-service")
public class UserController implements UserEndpoint{

	private final UserService userService;
	private final String verificationBaseUrl;
	
	
	/**
	 * @param userService
	 * @param verificationBaseUrl
	 */
	@Autowired
	public UserController(UserService userService,@Value("${app.verification.base-url}")  String verificationBaseUrl) {
		super();
		this.userService = userService;
		this.verificationBaseUrl = verificationBaseUrl;
	}

	@Override
	@PostMapping("/register")
	public ResponseEntity<UserLoginResponse> register(@Valid UserLoginRequest userLoginRequest) {
		// TODO Auto-generated method stub
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(userService.addUser(userLoginRequest, verificationBaseUrl));
	}

	@Override
	@PostMapping("/login")
	public ResponseEntity<UserLoginResponse> login(@Valid UserLoginRequest request) {
		// TODO Auto-generated method stub
		return ResponseEntity.ok().cacheControl(CacheControl.noStore())
                .body(userService.login(request));
	}

	@Override
	@GetMapping("/verify")
	public ResponseEntity<Void> verify(String code) {
		// TODO Auto-generated method stub
		return userService.verifyAccount(code) ? ResponseEntity.noContent().build()
                : ResponseEntity.badRequest().build();
	}

	@Override
	@GetMapping("/me")
	public ResponseEntity<UserLoginResponse> profile(Jwt jwt) throws Exception {
		 return ResponseEntity.ok().cacheControl(CacheControl.noStore())
	                .body(userService.getUserByEmail(jwt.getSubject()));
	}

}
