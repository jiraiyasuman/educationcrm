package com.admin_service.mapper;

import java.time.Duration;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import com.admin_service.dto.AdminLoginRequest;
import com.admin_service.dto.AdminLoginResponse;
import com.admin_service.entity.AdminLogin;

import jakarta.persistence.MappedSuperclass;

@Component

public class AdminLoginMapper {

	// ============== REGISTRATION DTO TO ENTITY ==============

    public AdminLogin mapToUser(AdminLoginRequest request) {

        if (request == null) {
            return null;
        }

        AdminLogin user = null;

        user.setName(request.getName());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setMobileNumber(request.getMobileNumber());
        user.setCity(request.getCity());

        return user;
    }


    // ============== ENTITY TO RESPONSE DTO ==============

    public AdminLoginResponse mapToUserResponse(AdminLogin user) {

        if (user == null) {
            return null;
        }

        return AdminLoginResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .username(user.getUsername())
                .email(user.getEmail())
                .mobileNumber(user.getMobileNumber())
                .city(user.getCity())
                .enable(user.isEnable())
                .status(user.getStatus())
                .roles(user.getRole())
                .build();
    }


    // ============== ENTITY TO LOGIN RESPONSE ==============

    public AdminLoginResponse mapToUserLoginResponse(
            AdminLogin user,
            Jwt jwt,
            Authentication authentication) {

        if (user == null || jwt == null
                || authentication == null) {

            throw new IllegalArgumentException(
                "User, JWT and authentication are required"
            );
        }

        List<String> roles = authentication
                .getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        long expiresIn = Duration.between(
                jwt.getIssuedAt(),
                jwt.getExpiresAt()
        ).getSeconds();

        return AdminLoginResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .username(user.getUsername())
                .email(user.getEmail())
                .status(user.getStatus())
                .roles(roles)
                .accessToken(jwt.getTokenValue())
                .tokenType("Bearer")
                .issuedAt(jwt.getIssuedAt())
                .expiresAt(jwt.getExpiresAt())
                .expiresIn(expiresIn)
                .build();
    }


    // ============== ENTITY LIST TO DTO LIST ==============

    public List<AdminLoginResponse> mapToUserResponseList(
            List<AdminLogin> users) {

        if (users == null) {
            return List.of();
        }

        return users.stream()
                .map(this::mapToUserResponse)
                .toList();
    }
}
