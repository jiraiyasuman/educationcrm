package com.admin_service.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.admin_service.entity.AuditLog;

@Repository
public interface AuditLogRepository
        extends JpaRepository<AuditLog, Long> {

    Page<AuditLog> findByEntityName(
            String entityName, Pageable pageable);

    Page<AuditLog> findByChangedBy(
            String changedBy, Pageable pageable);

    Page<AuditLog> findByAction(
            String action, Pageable pageable);

    Page<AuditLog> findByEntityNameAndAction(
            String entityName,
            String action,
            Pageable pageable);

    Page<AuditLog> findAllByOrderByChangeTimeDesc(
            Pageable pageable);

    List<AuditLog> findTop10ByOrderByChangeTimeDesc();

    long countByAction(String action);

    long countByChangedBy(String changedBy);

    @Query("""
        SELECT a FROM AuditLog a
        WHERE a.changeTime >= :start
        AND a.changeTime < :end
        ORDER BY a.changeTime DESC
        """)
    Page<AuditLog> findAuditLogsByDateRange(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end,
            Pageable pageable);

    @Query("""
        SELECT a FROM AuditLog a
        WHERE a.changedBy = :username
        AND a.changeTime >= :start
        AND a.changeTime < :end
        ORDER BY a.changeTime DESC
        """)
    Page<AuditLog> findUserActivity(
            @Param("username") String username,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end,
            Pageable pageable);

    @Query("""
        SELECT a.action, COUNT(a)
        FROM AuditLog a
        GROUP BY a.action
        """)
    List<Object[]> findAuditActionStatistics();
}
