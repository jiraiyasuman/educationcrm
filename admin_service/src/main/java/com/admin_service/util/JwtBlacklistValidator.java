package com.admin_service.util;

import org.springframework.stereotype.Component;

import com.admin_service.service.TokenBlacklistService;

import org.springframework.security.oauth2.core.*;
import org.springframework.security.oauth2.jwt.Jwt;
@Component
public class JwtBlacklistValidator implements OAuth2TokenValidator<Jwt> {
 private final TokenBlacklistService blacklist;
 public JwtBlacklistValidator(TokenBlacklistService blacklist){this.blacklist=blacklist;}
 public OAuth2TokenValidatorResult validate(Jwt jwt){
  try {if(!blacklist.isBlackListed(jwt.getTokenValue())) return OAuth2TokenValidatorResult.success();}
  catch(RuntimeException ex){return OAuth2TokenValidatorResult.failure(new OAuth2Error("invalid_token","Revocation status unavailable",null));}
  return OAuth2TokenValidatorResult.failure(new OAuth2Error("invalid_token","Token revoked",null));
 }
}