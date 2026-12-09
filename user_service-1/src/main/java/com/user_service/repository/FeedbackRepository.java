package com.user_service.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.user_service.entity.Feedback;
@Repository
public interface FeedbackRepository extends JpaRepository<Feedback,Long>{

	List<Feedback> findByuserEmail(String email);
	
	List<Feedback> findByReadStatus(String readStatus);
	
	List<Feedback> findByDateOfFeedback(LocalDateTime date);
	
	List<Feedback> findByDateOfFeedbackBetween(
            LocalDateTime startDate,
            LocalDateTime endDate
    );
	
	List<Feedback> findAllByOrderByDateOfFeedbackDescTimeOfFeedbackDesc();
	long countByReadStatus(String readStatus);
}