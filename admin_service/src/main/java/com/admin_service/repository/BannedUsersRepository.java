package com.admin_service.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.admin_service.entity.BannedUsers;

@Repository
public interface BannedUsersRepository
        extends JpaRepository<BannedUsers, Long> {

    Optional<BannedUsers> findByEmail(String email);

    Optional<BannedUsers> findByPhoneNumber(
            String phoneNumber);

    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(String phoneNumber);

    long deleteByEmail(String email);

    long deleteByPhoneNumber(String phoneNumber);

    Page<BannedUsers> findByCityIgnoreCase(
            String city, Pageable pageable);

    Page<BannedUsers> findByNameContainingIgnoreCase(
            String name, Pageable pageable);

    @Query("""
        SELECT b FROM BannedUsers b
        WHERE LOWER(b.name)
              LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR LOWER(b.email)
              LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR b.phoneNumber LIKE CONCAT('%', :keyword, '%')
        """)
    Page<BannedUsers> searchBannedUsers(
            @Param("keyword") String keyword,
            Pageable pageable);
}