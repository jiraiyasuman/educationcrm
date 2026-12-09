package com.admin_service.service;

import org.springframework.security.oauth2.jwt.Jwt;

public interface TokenBlacklistService {

	public void blacklistToken(Jwt jwt);
	public boolean isBlackListed(String token);
	public String hashToken(String token);
}
