package com.user_service.service;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.oauth2.jwt.Jwt;

import com.user_service.dto.UserLoginRequest;
import com.user_service.dto.UserLoginResponse;
import com.user_service.entity.User;

public interface UserService {

    UserLoginResponse login(UserLoginRequest loginRequest);

    void logout();

    void logout(Jwt jwt);

    UserLoginResponse addUser(
        UserLoginRequest request, String url
    );

    List<UserLoginResponse> getUsers();

    Page<UserLoginResponse> getUsersByPagination(
        Pageable pageable
    );

    UserLoginResponse getUserByEmail(String email);

    boolean verifyAccount(String verificationCode);

    void increaseFailedAttempt(User user);

    void resetAttempt(String email);

    void lock(User user);

    boolean unlockAccountTimeExpired(User user);

    void removeSessionMessage();

    UserLoginResponse updateUserBanStatus(
        String email, boolean banned
    );
}