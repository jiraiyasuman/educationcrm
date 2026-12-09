package com.user_service.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.user_service.entity.Orders;
@Repository
public interface OrdersChartRepository extends JpaRepository<Orders, Long>{

	// Total sales amount per day
	@Query("""
			SELECT o.dataOfPurchase, SUM(o.courseAmount)
			FROM Orders o
			GROUP BY o.dataOfPurchase
			ORDER BY o.dataOfPurchase
			""")
	List<Object[]> findCoursesAmountTotalSales();
	
	// Total number of sales for each course
	
	@Query("""
			SELECT o.courseName, COUNT(o)
			FROM Orders o 
			GROUP BY o.courseName
			ORDER BY COUNT(o) DESC
			""")
	List<Object[]> findCourseTotalSales();
	
	@Query("""
			SELECT o.dateOfPurchase, COUNT(0)
			FROM Orders o
			GROUP BY o.dateOfPurchase
			ORDER BY o.dateOfPurchase
			""")
	List<Object[]> findCoursesSoldPerDay();
	
	// Monthly sales report
	@Query("""
			SELECT YEAR(o.dateOfpurchase),
			MONTH(o.dateOfPurchase),
			SUM(o.courseAmount)
			FROM Orders o
			GROUP BY YEAR(o.dateOfPurchase),
			MONTH(o.dateOfPurchase)
			ORDER BY(o.dateOfPurchase),
			MONTH(o.dateOfPurchase)
			""")
	List<Object[]> findMonthlySales();
	
	// Sales within a specific date range
	@Query("""
			SELECT o.dateOfPurchase, SUM(o.courseAmount)
			FROM Orders o
			WHERE o.dataOfPurchase BETWEEN :startDate AND :endDate
			GROUP BY o.dateOfPurchase
			ORDER BY o.dateOfPurchase
			""")
	List<Object[]> findSalesBetweenDates(
			@Param("startDate")LocalDate startDate,
			@Param("endDate")LocalDate endDate
			);
}
