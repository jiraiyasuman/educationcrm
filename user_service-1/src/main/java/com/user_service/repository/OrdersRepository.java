package com.user_service.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.user_service.entity.Orders;
@Repository
public interface OrdersRepository extends JpaRepository<Orders, Long>{

	// find Orders by user emails
	List<Orders> findByUserEmail(String email);
	// find Orders by orderId
	Optional<Orders> findByOrderId(String orderId);
	
	// find orders by paymentId
	Optional<Orders> findByPaymentId(String paymentId);
	// find Orders by courseName
	List<Orders> findByCourseName(String courseName);
	// find orders by ordersId
	List<Orders> findByOrderIdIn(Collection<String> orderId);
	// checks whether orderId exists or not
	boolean existsByOrderId(String orderId);
	//checks whether paymentId exists or not
	boolean existsByPaymentId(String paymentId);
	//find a list of orders between two dates
	List<Orders> findByDateOfPurchaseBetween(
			LocalDateTime startDate,
			LocalDateTime endDate
			);
	@Query("""
			SELECT o
			FROM Orders o
			WHERE o.userEmail = :email
			ORDER BY o.dateOfPurchase DESC
			""")
	List<Orders> findPurchasedCoursesByEmail(
			@Param("email")String email
			);
	// find Orders by CustomersCourseByEmail
	@Query("""
			SELECT o
			FROM Orders o
			WHERE o.userEmail = :email
			""")
	List<Orders> findCustomerCourseByEmail(
			@Param("email") String email
			);
	// find TotalSalesAmount
	@Query("""
			SELECT COALESCE(SUM(o.courseAmount), 0)
			FROM Orders o
			""")
	BigDecimal findTotalSalesAmount();
	
	@Query("""
			SELECT COALESCE(SUM(o.courseAmount), 0)
			FROM Orders o
			WHERE o.orderId IN :orderIds
			""")
	BigDecimal findTotalSalesByOrderIds(
			@Param("orderIds") Collection<String> orderIds
			);
	
	
	
	
	
}
