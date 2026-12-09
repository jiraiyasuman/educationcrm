package com.user_service.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.user_service.entity.Feedback;

public interface FeedbackService {

	public void sendFeedback(Feedback feedback);
	
	public Page<Feedback> getAllFeedbacksByPagination(Pageable pageable);
	
	public Feedback getFeedback(Long id);
	
	public boolean updateFeedbackStatus(Long id, String status);
	
}
