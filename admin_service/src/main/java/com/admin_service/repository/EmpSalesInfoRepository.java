package com.admin_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import com.admin_service.entity.EmployeeOrders;
import com.admin_service.service.EmployeeOrderProjection;

public interface EmpSalesInfoRepository
        extends Repository<EmployeeOrders, String> {

    @Query(value = """
        SELECT e.name AS employeeName,
               e.email AS employeeEmail,
               e.phone_number AS employeePhoneNumber,
               eo.order_id AS orderId
        FROM employee e
        INNER JOIN employee_orders eo
            ON e.email = eo.employee_email
        """, nativeQuery = true)
    List<EmployeeOrderProjection> findEmployeeOrderMappings();

    @Query(value = """
        SELECT e.name AS employeeName,
               e.email AS employeeEmail,
               e.phone_number AS employeePhoneNumber,
               eo.order_id AS orderId
        FROM employee e
        INNER JOIN employee_orders eo
            ON e.email = eo.employee_email
        WHERE e.email = :email
        """, nativeQuery = true)
    List<EmployeeOrderProjection> findEmployeeOrderMappingsByEmail(
            @Param("email") String email);

    @Query("""
        SELECT eo.employeeEmail, COUNT(DISTINCT eo.orderId)
        FROM EmployeeOrders eo
        GROUP BY eo.employeeEmail
        """)
    List<Object[]> findTotalOrdersByEachEmployee();

    @Query("""
        SELECT COUNT(DISTINCT eo.orderId)
        FROM EmployeeOrders eo
        """)
    long findTotalOrdersByAllEmployees();

    @Query("""
        SELECT DISTINCT eo.orderId
        FROM EmployeeOrders eo
        """)
    List<String> findDistinctOrderIds();
}