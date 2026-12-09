package com.admin_service.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.admin_service.entity.EmployeeOrders;

@Repository
public interface EmployeeOrdersRepository
        extends JpaRepository<EmployeeOrders, String> {

    List<EmployeeOrders> findByEmployeeEmail(
            String employeeEmail);

    Page<EmployeeOrders> findByEmployeeEmail(
            String employeeEmail, Pageable pageable);

    List<EmployeeOrders> findByOrderId(String orderId);

    Optional<EmployeeOrders> findByOrderIdAndEmployeeEmail(
            String orderId, String employeeEmail);

    boolean existsByOrderId(String orderId);

    boolean existsByOrderIdAndEmployeeEmail(
            String orderId, String employeeEmail);

    long countByEmployeeEmail(String employeeEmail);

    long deleteByOrderId(String orderId);

    long deleteByOrderIdAndEmployeeEmail(
            String orderId, String employeeEmail);

    @Query("""
        SELECT DISTINCT eo.orderId
        FROM EmployeeOrders eo
        WHERE eo.employeeEmail = :email
        """)
    List<String> findOrderIdsByEmployeeEmail(
            @Param("email") String email);

    @Query("""
        SELECT DISTINCT eo.employeeEmail
        FROM EmployeeOrders eo
        WHERE eo.orderId = :orderId
        """)
    List<String> findEmployeesByOrderId(
            @Param("orderId") String orderId);

    @Query("""
        SELECT COUNT(DISTINCT eo.orderId)
        FROM EmployeeOrders eo
        """)
    long countTotalAssignedOrders();

    @Query("""
        SELECT DISTINCT eo.orderId
        FROM EmployeeOrders eo
        """)
    List<String> findAllAssignedOrderIds();
}