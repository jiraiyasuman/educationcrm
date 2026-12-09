package com.admin_service.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.admin_service.entity.Course;

@Repository
public interface CourseRepository
        extends JpaRepository<Course, Long> {

    Optional<Course> findByName(String name);

    Optional<Course> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);

    Page<Course> findByNameContainingIgnoreCase(
            String name, Pageable pageable);

    List<Course> findByIdIn(List<Long> ids);

    Page<Course> findByDiscountedPriceBetween(
            BigDecimal minPrice,
            BigDecimal maxPrice,
            Pageable pageable);

    List<Course> findAllByOrderByNameAsc();

    @Query("""
        SELECT c.name
        FROM Course c
        ORDER BY c.name ASC
        """)
    List<String> findAllCourseNames();

    @Query("""
        SELECT c FROM Course c
        WHERE LOWER(c.name)
              LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR LOWER(c.description)
              LIKE LOWER(CONCAT('%', :keyword, '%'))
        """)
    Page<Course> searchCourses(
            @Param("keyword") String keyword,
            Pageable pageable);

    @Query("""
        SELECT c FROM Course c
        WHERE c.discountedPrice < c.originalPrice
        """)
    Page<Course> findDiscountedCourses(Pageable pageable);

    @Query("""
        SELECT COALESCE(AVG(c.discountedPrice), 0)
        FROM Course c
        """)
    Double findAverageCoursePrice();

    @Query("""
        SELECT MIN(c.discountedPrice)
        FROM Course c
        """)
    BigDecimal findMinimumCoursePrice();

    @Query("""
        SELECT MAX(c.discountedPrice)
        FROM Course c
        """)
    BigDecimal findMaximumCoursePrice();
}
