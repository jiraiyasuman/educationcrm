package com.admin_service.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.admin_service.entity.Inquiry;
import com.admin_service.entity.Status;

@Repository
public interface InquiryRepository
        extends JpaRepository<Inquiry, Long> {

    List<Inquiry> findByPhoneNumber(String phoneNumber);

    List<Inquiry> findByPhoneNumberOrderByDateOfEnquiryDesc(
            String phoneNumber);

    Page<Inquiry> findByEmpEmail(
            String empEmail, Pageable pageable);

    Page<Inquiry> findByStatus(
            Status status, Pageable pageable);

    Page<Inquiry> findByEmpEmailAndStatus(
            String empEmail,
            Status status,
            Pageable pageable);

    Page<Inquiry> findByInterestedCourseIgnoreCase(
            String interestedCourse,
            Pageable pageable);

    Page<Inquiry> findByInquiryTypeIgnoreCase(
            String inquiryType,
            Pageable pageable);

    long countByStatus(Status status);

    long countByEmpEmail(String empEmail);

    long countByEmpEmailAndStatus(
            String empEmail, Status status);

    boolean existsByPhoneNumber(String phoneNumber);

    @Query("""
        SELECT i FROM Inquiry i
        WHERE LOWER(i.name)
              LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR i.phoneNumber LIKE CONCAT('%', :keyword, '%')
        OR LOWER(i.interestedCourse)
              LIKE LOWER(CONCAT('%', :keyword, '%'))
        """)
    Page<Inquiry> searchInquiries(
            @Param("keyword") String keyword,
            Pageable pageable);

    @Query("""
        SELECT i FROM Inquiry i
        WHERE i.dateOfEnquiry >= :start
        AND i.dateOfEnquiry < :end
        ORDER BY i.dateOfEnquiry DESC
        """)
    Page<Inquiry> findInquiriesByDateRange(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end,
            Pageable pageable);

    @Query("""
        SELECT i.status, COUNT(i)
        FROM Inquiry i
        GROUP BY i.status
        """)
    List<Object[]> findInquiryCountByStatus();

    @Query("""
        SELECT i.interestedCourse, COUNT(i)
        FROM Inquiry i
        GROUP BY i.interestedCourse
        ORDER BY COUNT(i) DESC
        """)
    List<Object[]> findInquiryCountByCourse();

    @Query("""
        SELECT i.empEmail, COUNT(i)
        FROM Inquiry i
        GROUP BY i.empEmail
        ORDER BY COUNT(i) DESC
        """)
    List<Object[]> findInquiryCountByEmployee();
}