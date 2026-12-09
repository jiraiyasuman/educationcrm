package com.admin_service.config;

import java.time.Duration;
import java.util.Base64;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;

import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;

import com.admin_service.util.JwtBlacklistValidator;
import com.nimbusds.jose.jwk.source.ImmutableSecret;

@Configuration
public class JwtConfig {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.issuer}")
    private String applicationIssuer;

    @Value("${app.jwt.audience}")
    private String applicationAudience;

    @Value("${app.security.audience}")
    private String serviceAudience;

    @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    private String keycloakIssuer;

    // Generate the secret key for application JWTs
    @Bean
    public SecretKey jwtSecretKey() {

        byte[] decodedKey = Base64.getDecoder().decode(secret);

        if (decodedKey.length < 32) {
            throw new IllegalArgumentException(
                "JWT secret must contain at least 256 bits"
            );
        }

        return new SecretKeySpec(decodedKey, "HmacSHA256");
    }

    // Encoder for generating application JWTs
    @Bean
    public JwtEncoder jwtEncoder(SecretKey secretKey) {

        return new NimbusJwtEncoder(
            new ImmutableSecret<>(secretKey)
        );
    }

    // Decoder for application-generated JWTs
    @Bean("applicationJwtDecoder")
    public JwtDecoder applicationJwtDecoder(
            SecretKey secretKey,
            JwtBlacklistValidator blacklistValidator) {

        NimbusJwtDecoder decoder = NimbusJwtDecoder
                .withSecretKey(secretKey)
                .macAlgorithm(MacAlgorithm.HS256)
                .build();

        OAuth2TokenValidator<Jwt> validator =
                new DelegatingOAuth2TokenValidator<>(
                    new JwtTimestampValidator(Duration.ZERO),
                    new JwtIssuerValidator(applicationIssuer),
                    audienceValidator(applicationAudience),
                    expirationRequired(),
                    jwt -> jwt.getId() != null && jwt.getSubject() != null
                        ? OAuth2TokenValidatorResult.success()
                        : OAuth2TokenValidatorResult.failure(new OAuth2Error("invalid_token")),
                    blacklistValidator
                );

        decoder.setJwtValidator(validator);

        return decoder;
    }

    // Decoder for Keycloak-issued JWTs
    @Bean("keycloakJwtDecoder")
    public JwtDecoder keycloakJwtDecoder() {

        NimbusJwtDecoder decoder = NimbusJwtDecoder
                .withIssuerLocation(keycloakIssuer)
                .build();

        OAuth2TokenValidator<Jwt> validator =
                new DelegatingOAuth2TokenValidator<>(
                    new JwtTimestampValidator(Duration.ZERO),
                    new JwtIssuerValidator(keycloakIssuer),
                    audienceValidator(serviceAudience),
                    expirationRequired()
                );

        decoder.setJwtValidator(validator);

        return decoder;
    }

    // Validate the audience claim
    private OAuth2TokenValidator<Jwt> audienceValidator(
            String audience) {

        return jwt -> {

            if (jwt.getAudience() != null
                    && jwt.getAudience().contains(audience)) {

                return OAuth2TokenValidatorResult.success();
            }

            return OAuth2TokenValidatorResult.failure(
                new OAuth2Error(
                    "invalid_token",
                    "Invalid or missing token audience",
                    null
                )
            );
        };
    }

    // Ensure the expiration claim is present
    private OAuth2TokenValidator<Jwt> expirationRequired() {

        return jwt -> {

            if (jwt.getExpiresAt() != null && jwt.getExpiresAt().isAfter(java.time.Instant.now())) {
                return OAuth2TokenValidatorResult.success();
            }

            return OAuth2TokenValidatorResult.failure(
                new OAuth2Error(
                    "invalid_token",
                    "Expiration claim is required",
                    null
                )
            );
        };
    }
}
