package com.admin_service.service.impl;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.time.Instant;
import java.util.HexFormat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import com.admin_service.service.TokenBlacklistService;

import lombok.extern.slf4j.Slf4j;
@Service
@Slf4j
public class TokenBlacklistServiceImpl implements TokenBlacklistService{

	private static final String PREFIX = "jwt:blacklist:";
	private final StringRedisTemplate redisTemplate;
	
	/**
	 * @param redisTemplate
	 */
	@Autowired
	public TokenBlacklistServiceImpl(StringRedisTemplate redisTemplate) {
		super();
		this.redisTemplate = redisTemplate;
	}

	@Override
	public void blacklistToken(Jwt jwt) {
		// TODO Auto-generated method stub
		Instant expiration = jwt.getExpiresAt();
		if(expiration == null) {
			throw new IllegalArgumentException("Token expiration is missing");
		}
		Duration remainingTime = Duration.between(Instant.now(), expiration);
		if(remainingTime.isNegative() || remainingTime.isZero()) {
			return;
		}
		String key = PREFIX+hashToken(jwt.getTokenValue());
		redisTemplate.opsForValue().set(key,"REVOKED",remainingTime.plusMillis(1));
		
	}

	@Override
	public boolean isBlackListed(String token) {
		// TODO Auto-generated method stub
		String key = PREFIX+hashToken(token);
		return !Boolean.FALSE.equals(redisTemplate.hasKey(key));
	}

	@Override
	public String hashToken(String token) {
		// TODO Auto-generated method stub
		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			byte hash[]= digest.digest(token.getBytes(StandardCharsets.UTF_8));
		return HexFormat.of().formatHex(hash);
		}catch (NoSuchAlgorithmException e) {
			// TODO: handle exception
			throw new IllegalStateException("Unable to hash JWT",e);
		}
	}

}
