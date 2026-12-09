package com.user_service.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;

import org.springframework.stereotype.Service;

import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.user_service.config.security.MyUserDetails;

import com.user_service.dto.UserLoginRequest;
import com.user_service.dto.UserLoginResponse;

import com.user_service.entity.Role;
import com.user_service.entity.Status;
import com.user_service.entity.User;

import com.user_service.mapper.UserMapper;
import com.user_service.repository.UserRepository;

import com.user_service.service.JwtService;
import com.user_service.service.TokenBlacklistService;
import com.user_service.service.UserService;

import com.user_service.util.NotificationUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Service
public class UserServiceImpl implements UserService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final NotificationUtil commonUtil;
    private final TokenBlacklistService tokenBlacklistService;
    private final UserMapper userMapper;
    private final TransactionTemplate tx;

    @Value("${app.account.max-failed-attempts:3}")
    private int maxFailedAttempts;

    @Value("${app.account.lock-duration-minutes:10}")
    private long lockDurationMinutes;


    // ================= CONSTRUCTOR =================

    public UserServiceImpl(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            NotificationUtil commonUtil,
            TokenBlacklistService tokenBlacklistService,
            UserMapper userMapper,
            PlatformTransactionManager transactionManager) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.commonUtil = commonUtil;
        this.tokenBlacklistService = tokenBlacklistService;
        this.userMapper = userMapper;

        this.tx = new TransactionTemplate(transactionManager);

        this.tx.setPropagationBehavior(
            TransactionDefinition.PROPAGATION_REQUIRES_NEW
        );
    }


    // ================= LOGIN =================

    @Override
    public UserLoginResponse login(UserLoginRequest request) {

        if (request == null || request.getEmail() == null
                || request.getEmail().isBlank()
                || request.getPassword() == null
                || request.getPassword().isBlank()) {
            throw new BadCredentialsException("Invalid email or password");
        }

        String email = request.getEmail().trim();

        // Unlock account if the lock duration has expired.

        tx.executeWithoutResult(status -> {

            userRepository.findByEmail(email)
                    .ifPresent(this::unlockAccountTimeExpired);
        });

        Authentication authentication;

        try {

            authentication = authenticationManager.authenticate(

                new UsernamePasswordAuthenticationToken(
                    email,
                    request.getPassword()
                )
            );

        } catch (BadCredentialsException exception) {

            // Save failed attempts in an independent transaction.

            tx.executeWithoutResult(status -> {

                userRepository.findByEmail(email)

                        .filter(User::isEnable)

                        .filter(User::isAccountNonLocked)

                        .filter(user -> !user.isBanStatus())
                        .filter(user -> user.getRole() == Role.USER)
                        .filter(user -> user.getStatus() == Status.ACTIVE)

                        .ifPresent(this::increaseFailedAttempt);
            });

            throw exception;
        }

        if (!authentication.isAuthenticated()) {

            throw new BadCredentialsException(
                "Invalid email or password"
            );
        }

        // Only user accounts can use the user login endpoint.

        boolean isUser = authentication.getAuthorities()
                .stream()
                .anyMatch(authority ->
                    "ROLE_USER".equals(authority.getAuthority())
                );

        if (!isUser) {

            throw new BadCredentialsException(
                "Invalid user credentials"
            );
        }

        MyUserDetails principal =
                (MyUserDetails) authentication.getPrincipal();

        User user = principal.getUser();

        if (!user.isEnable() || !user.isAccountNonLocked()
                || user.isBanStatus() || user.getStatus() != Status.ACTIVE
                || user.getRole() != Role.USER) {
            throw new BadCredentialsException("Invalid user credentials");
        }

        // Reset failed attempts after successful login.

        tx.executeWithoutResult(status -> {

            userRepository.resetFailedAttempt(user.getEmail());
        });

        // Generate signed application JWT.

        Jwt jwt = jwtService.generateToken(authentication);

        // Manual entity-to-DTO mapping.

        return userMapper.mapToUserLoginResponse(
            user,
            jwt,
            authentication
        );
    }


    // ================= LOGOUT =================

    @Override
    @PreAuthorize("hasAuthority('TOKEN_USER')")
    public void logout() {

        Authentication authentication =
                SecurityContextHolder.getContext()
                        .getAuthentication();

        if (authentication == null
                || !(authentication.getPrincipal() instanceof Jwt jwt)) {

            throw new BadCredentialsException(
                "Valid JWT is required"
            );
        }

        revokeCurrentToken(jwt);
    }

    @Override
    @PreAuthorize("hasAuthority('TOKEN_USER')")
    public void logout(Jwt jwt) {
        revokeCurrentToken(jwt);
    }

    private void revokeCurrentToken(Jwt jwt) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (jwt == null || authentication == null
                || !authentication.isAuthenticated()
                || !(authentication.getPrincipal() instanceof Jwt current)
                || !current.getTokenValue().equals(jwt.getTokenValue())) {
            throw new BadCredentialsException("Valid current JWT is required");
        }

        tokenBlacklistService.blacklistToken(current);

        SecurityContextHolder.clearContext();
    }


    // ================= REGISTER USER =================

    @Override
    @Transactional
    public UserLoginResponse addUser(
            UserLoginRequest request,
            String url) {

        if (request == null || request.getEmail() == null
                || request.getEmail().isBlank()
                || request.getPassword() == null
                || request.getPassword().isBlank()
                || request.getUsername() == null
                || request.getUsername().isBlank()
                || request.getMobileNumber() == null
                || request.getMobileNumber().isBlank()
                || request.getName() == null || request.getName().isBlank()
                || request.getCity() == null || request.getCity().isBlank()) {
            throw new IllegalArgumentException("Required registration fields are missing");
        }

        String email = request.getEmail().trim();

        if (userRepository.existsByEmail(email)) {

            throw new IllegalArgumentException(
                "Email address already registered"
            );
        }

        if (userRepository.existsByUsername(
                request.getUsername())) {

            throw new IllegalArgumentException(
                "Username already exists"
            );
        }

        if (userRepository.existsByMobileNumber(
                request.getMobileNumber())) {

            throw new IllegalArgumentException(
                "Mobile number already registered"
            );
        }

        // Create entity using manual mapper.

        User user = userMapper.mapToUser(request);
        user.setEmail(email);

        // BCrypt password hashing.

        user.setPassword(
            passwordEncoder.encode(request.getPassword())
        );

        // Initialize account security fields.

        user.setEnable(false);

        user.setAccountNonLocked(true);

        user.setFailedAttempt(0);

        user.setLockTime(null);

        user.setBanStatus(false);

        // Server-controlled authorization.

        user.setRole(Role.USER);

        user.setStatus(Status.ACTIVE);

        // Generate verification code.

        user.setVerificationCode(
            UUID.randomUUID().toString()
        );

        user.setVerificationCodeExpiry(
            LocalDateTime.now().plusHours(24)
        );

        // Persist entity.

        User savedUser = userRepository.save(user);

        // Send verification email.

        commonUtil.sendEmail(savedUser, url);

        // Return safe response DTO.

        return userMapper.mapToUserResponse(savedUser);
    }


    // ================= GET ALL USERS =================

    @Override
    @PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
    @Transactional(readOnly = true)
    public List<UserLoginResponse> getUsers() {

        return userRepository.findAll()

                .stream()

                .map(userMapper::mapToUserResponse)

                .toList();
    }


    // ================= PAGINATED USERS =================

    @Override
    @PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
    @Transactional(readOnly = true)
    public Page<UserLoginResponse> getUsersByPagination(
            Pageable pageable) {

        return userRepository.findAll(pageable)

                .map(userMapper::mapToUserResponse);
    }


    // ================= USER PROFILE =================

    @Override
    @PreAuthorize("""
        hasAnyRole('ADMIN','SERVICE_ADMIN')
        or
        (hasRole('USER') and #p0 == authentication.name)
        """)
    @Transactional(readOnly = true)
    public UserLoginResponse getUserByEmail(String email) {

        User user = userRepository.findByEmail(email)

                .orElseThrow(() ->
                    new UsernameNotFoundException(
                        "User not found"
                    )
                );

        return userMapper.mapToUserResponse(user);
    }


    // ================= VERIFY ACCOUNT =================

    @Override
    @Transactional
    public boolean verifyAccount(String verificationCode) {

        if (verificationCode == null
                || verificationCode.isBlank()) {

            return false;
        }

        return userRepository

                .findByVerificationCode(verificationCode)

                .filter(user -> user.getVerificationCodeExpiry() != null
                        && user.getVerificationCodeExpiry().isAfter(LocalDateTime.now()))
                .filter(user -> !user.isBanStatus())
                .map(user -> {

                    user.setEnable(true);

                    user.setVerificationCode(null);
                    user.setVerificationCodeExpiry(null);

                    userRepository.save(user);

                    return true;
                })

                .orElse(false);
    }


    // ================= FAILED ATTEMPTS =================

    @Override
    @Transactional
    public void increaseFailedAttempt(User user) {

        if (user == null) {
            return;
        }

        userRepository.incrementAttemptAndLock(

            user.getEmail(),

            maxFailedAttempts,

            LocalDateTime.now()
        );
    }


    // ================= RESET ATTEMPTS =================

    @Override
    @Transactional
    public void resetAttempt(String email) {

        userRepository.resetFailedAttempt(email);
    }


    // ================= LOCK ACCOUNT =================

    @Override
    @Transactional
    public void lock(User user) {

        if (user == null) {
            return;
        }

        userRepository.lockAccount(
            user.getEmail(),
            LocalDateTime.now()
        );
    }


    // ================= UNLOCK ACCOUNT =================

    @Override
    @Transactional
    public boolean unlockAccountTimeExpired(User user) {

        if (user == null
                || user.isAccountNonLocked()
                || user.getLockTime() == null) {

            return false;
        }

        LocalDateTime expiryTime = LocalDateTime.now()
                .minusMinutes(lockDurationMinutes);

        return userRepository.unlockAccountIfExpired(
            user.getEmail(),
            expiryTime
        ) > 0;
    }


    // ================= BAN / UNBAN USER =================

    @Override
    @PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
    @Transactional
    public UserLoginResponse updateUserBanStatus(
            String email,
            boolean banned) {

        User user = userRepository.findByEmail(email)

                .orElseThrow(() ->
                    new UsernameNotFoundException(
                        "User not found"
                    )
                );

        user.setBanStatus(banned);

        User updatedUser = userRepository.save(user);

        return userMapper.mapToUserResponse(updatedUser);
    }


    @Override
    public void removeSessionMessage() {

        if (RequestContextHolder.getRequestAttributes()
                instanceof ServletRequestAttributes attributes) {

            HttpServletRequest request = attributes.getRequest();

            HttpSession session = request.getSession(false);

            if (session != null) {

                session.removeAttribute("successMsg");
                session.removeAttribute("errorMsg");
            }
        }
    }
}