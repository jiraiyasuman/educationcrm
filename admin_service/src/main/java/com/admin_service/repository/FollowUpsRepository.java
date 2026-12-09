package com.admin_service.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.admin_service.entity.FollowUps;

@Repository
public interface FollowUpsRepository
        extends JpaRepository<FollowUps, Long> {

    Optional<FollowUps> findByPhoneNumber(
            String phoneNumber);

    boolean existsByPhoneNumber(
            String phoneNumber);

    List<FollowUps> findByEmployeeEmail(
            String employeeEmail);

    Page<FollowUps> findByEmployeeEmail(
            String employeeEmail,
            Pageable pageable);

    List<FollowUps>
        findByEmployeeEmailAndFollowUpDateGreaterThanEqualAndFollowUpDateLessThan(
            String employeeEmail,
            LocalDateTime start,
            LocalDateTime end);

    List<FollowUps> findByFollowUpDateBefore(
            LocalDateTime dateTime);

    List<FollowUps> findByFollowUpDateAfter(
            LocalDateTime dateTime);

    long deleteByPhoneNumber(String phoneNumber);

    long countByEmployeeEmail(String employeeEmail);

    @Query("""
        SELECT f FROM FollowUps f
        WHERE f.employeeEmail = :email
        AND f.followUpDate >= :start
        AND f.followUpDate < :end
        ORDER BY f.followUpDate ASC
        """)
    List<FollowUps> findMyFollowUps(
            @Param("email") String email,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end);
}