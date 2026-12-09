package com.user_service.repository;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.user_service.entity.User;

@Repository
public interface UserRepository
        extends JpaRepository<User, Long> {

    // ================= FIND USER =================

    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);

    Optional<User> findByVerificationCode(
        String verificationCode
    );


    // ================= DUPLICATE CHECK =================

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsByMobileNumber(String mobileNumber);


    // ================= FAILED ATTEMPTS =================

    @Modifying(
        clearAutomatically = true,
        flushAutomatically = true
    )
    @Query(value = """
        UPDATE `user`
        SET
            lock_time = CASE
                WHEN failed_attempt + 1 >= :maxAttempts
                THEN :lockTime
                ELSE lock_time
            END,

            is_account_non_locked = CASE
                WHEN failed_attempt + 1 >= :maxAttempts
                THEN FALSE
                ELSE TRUE
            END,

            failed_attempt = failed_attempt + 1

        WHERE email = :email
          AND enable = TRUE
          AND is_account_non_locked = TRUE
        """, nativeQuery = true)
    int incrementAttemptAndLock(

        @Param("email") String email,

        @Param("maxAttempts") int maxAttempts,

        @Param("lockTime") LocalDateTime lockTime
    );


    // ================= RESET ATTEMPTS =================

    @Modifying(
        clearAutomatically = true,
        flushAutomatically = true
    )
    @Query(value = """
        UPDATE `user`
        SET failed_attempt = 0
        WHERE email = :email
          AND is_account_non_locked = TRUE
        """, nativeQuery = true)
    int resetFailedAttempt(
        @Param("email") String email
    );


    // ================= LOCK ACCOUNT =================

    @Modifying(
        clearAutomatically = true,
        flushAutomatically = true
    )
    @Query(value = """
        UPDATE `user`
        SET is_account_non_locked = FALSE,
            lock_time = :lockTime
        WHERE email = :email
          AND is_account_non_locked = TRUE
        """, nativeQuery = true)
    int lockAccount(

        @Param("email") String email,

        @Param("lockTime") LocalDateTime lockTime
    );


    // ================= UNLOCK ACCOUNT =================

    @Modifying(
        clearAutomatically = true,
        flushAutomatically = true
    )
    @Query(value = """
        UPDATE `user`
        SET is_account_non_locked = TRUE,
            failed_attempt = 0,
            lock_time = NULL
        WHERE email = :email
          AND is_account_non_locked = FALSE
          AND lock_time <= :expiryTime
        """, nativeQuery = true)
    int unlockAccountIfExpired(

        @Param("email") String email,

        @Param("expiryTime") LocalDateTime expiryTime
    );
}
