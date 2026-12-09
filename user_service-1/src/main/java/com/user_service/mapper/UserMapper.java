package com.user_service.mapper;

import java.time.Duration;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import com.user_service.dto.UserLoginRequest;
import com.user_service.dto.UserLoginResponse;
import com.user_service.entity.User;

@Component
public class UserMapper {

    // ============== REGISTRATION DTO TO ENTITY ==============

    public User mapToUser(UserLoginRequest request) {

        if (request == null) {

            throw new IllegalArgumentException(
                "User request cannot be null"
            );
        }

        User user = null;

        user.setName(request.getName());

        user.setUsername(request.getUsername());

        user.setEmail(request.getEmail());

        user.setMobileNumber(request.getMobileNumber());

        user.setCity(request.getCity());

        // Password encoding is handled by UserServiceImpl.

        return user;
    }


    // ============== ENTITY TO RESPONSE DTO ==============

    public UserLoginResponse mapToUserResponse(User user) {

        if (user == null) {
            return null;
        }

        List<String> roles = user.getRole() == null
                ? List.of()
                : List.of("ROLE_" + user.getRole().name());

        return UserLoginResponse.builder()

                .id(user.getId())

                .name(user.getName())

                .username(user.getUsername())

                .email(user.getEmail())

                .mobileNumber(user.getMobileNumber())

                .city(user.getCity())

                .enable(user.isEnable())

                .status(user.getStatus())

                .roles(roles)

                .build();
    }


    // ============== ENTITY TO LOGIN RESPONSE ==============

    public UserLoginResponse mapToUserLoginResponse(

            User user,

            Jwt jwt,

            Authentication authentication) {

        if (user == null || jwt == null
                || authentication == null
                || !authentication.isAuthenticated()) {

            throw new IllegalArgumentException(
                "Authenticated user and JWT are required"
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

        return UserLoginResponse.builder()

                .id(user.getId())

                .name(user.getName())

                .username(user.getUsername())

                .email(user.getEmail())

                .mobileNumber(user.getMobileNumber())

                .city(user.getCity())

                .enable(user.isEnable())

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

    public List<UserLoginResponse> mapToUserResponseList(
            List<User> users) {

        if (users == null) {

            return List.of();
        }

        return users.stream()

                .map(this::mapToUserResponse)

                .toList();
    }
}