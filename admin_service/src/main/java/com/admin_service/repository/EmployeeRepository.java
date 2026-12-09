package com.admin_service.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.admin_service.entity.Employee;
import com.admin_service.service.EmployeeProjection;

@Repository
public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(String email);

    Optional<Employee> findByPhoneNumber(String phoneNumber);

    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(String phoneNumber);

    Page<Employee> findByCityIgnoreCase(
            String city, Pageable pageable);

    Page<Employee> findByNameContainingIgnoreCase(
            String name, Pageable pageable);

    List<Employee> findByEmailIn(List<String> emails);

    long countByCityIgnoreCase(String city);

    @Query("""
        SELECT e.email
        FROM Employee e
        ORDER BY e.email
        """)
    List<String> findAllEmployeeEmails();

    @Query("""
        SELECT e FROM Employee e
        WHERE LOWER(e.name)
              LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR LOWER(e.email)
              LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR e.phoneNumber LIKE CONCAT('%', :keyword, '%')
        """)
    Page<Employee> searchEmployees(
            @Param("keyword") String keyword,
            Pageable pageable);

    Optional<EmployeeProjection> findProjectedByEmail(
            String email);

    Page<EmployeeProjection> findAllProjectedBy(
            Pageable pageable);
}
