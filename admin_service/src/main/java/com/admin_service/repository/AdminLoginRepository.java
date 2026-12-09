package com.admin_service.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.admin_service.entity.AdminLogin;
import com.admin_service.entity.AdminStatus;
import com.admin_service.entity.Role;

import jakarta.persistence.LockModeType;

@Repository
public interface AdminLoginRepository
        extends JpaRepository<AdminLogin, Long> {

    Optional<AdminLogin> findByUsername(String username);

    Optional<AdminLogin> findByEmail(String email);

    Optional<AdminLogin> findByMobileNumber(String mobileNumber);

    Optional<AdminLogin> findByVerificationCode(
            String verificationCode);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByMobileNumber(String mobileNumber);

    Page<AdminLogin> findByStatus(
            AdminStatus status, Pageable pageable);

    Page<AdminLogin> findByRole(
            Role role, Pageable pageable);

    List<AdminLogin> findByAccountNonLockedFalseAndLockTimeBefore(
            LocalDateTime lockTime);

    long countByStatus(AdminStatus status);

    @Query("""
        SELECT a FROM AdminLogin a
        WHERE a.username = :identifier
        OR a.email = :identifier
        """)
    Optional<AdminLogin> findByUsernameOrEmail(
            @Param("identifier") String identifier);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT a FROM AdminLogin a
        WHERE a.username = :username
        """)
    Optional<AdminLogin> findByUsernameForUpdate(
            @Param("username") String username);

    @Query("""
        SELECT a FROM AdminLogin a
        WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR LOWER(a.email) LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR LOWER(a.username) LIKE LOWER(CONCAT('%', :keyword, '%'))
        """)
    Page<AdminLogin> searchAdmins(
            @Param("keyword") String keyword,
            Pageable pageable);
}