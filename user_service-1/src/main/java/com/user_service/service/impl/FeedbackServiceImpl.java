package com.user_service.service.impl;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.user_service.entity.Feedback;
import com.user_service.repository.FeedbackRepository;
import com.user_service.service.FeedbackService;

import lombok.extern.slf4j.Slf4j;
@Service
@Slf4j
public class FeedbackServiceImpl implements FeedbackService{

	Logger log=LoggerFactory.getLogger(FeedbackServiceImpl.class);
private final FeedbackRepository feedbackRepository;
	
	/**
	 * @param feedbackRepository
	 */
	@Autowired
	public FeedbackServiceImpl(FeedbackRepository feedbackRepository) {
		super();
		this.feedbackRepository = feedbackRepository;
	}
	
	@Override
	@Transactional
	@PreAuthorize("hasRole('USER')")
	public void sendFeedback(Feedback feedback) {
		// TODO Auto-generated method stub
		log.info("FeedbackServiceImpl{} : sendFeedback{} : successMessage : 'feedback saved successfully'");
		feedbackRepository.save(feedback);
	}

	@Override
	@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
	public Page<Feedback> getAllFeedbacksByPagination(Pageable pageable) {
		// TODO Auto-generated method stub
		log.info("FeedbackServiceImpl{}=: getAllFeedbacksByPagination{} : successMessage : 'getAllFeedbacksByPagination has been fetched successfully'");
		return feedbackRepository.findAll(pageable);
	}

	@Override
	@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
	@Cacheable(cacheNames = "feedback",key = "#p0.toString()",sync = true)
	public Feedback getFeedback(Long id) {
		// TODO Auto-generated method stub
		log.info("FeedbackServiceImpl{} : getFeedback{} : successMessage : 'getFeedback has been fetched successfully'");
		return feedbackRepository.findById(id).orElseThrow();
	}

	@Override
	@PreAuthorize("hasAnyRole('ADMIN', 'SERVICE_ADMIN')")
	@Transactional
	@CacheEvict(
	    cacheNames = "feedback",
	    key = "#p0.toString()",
	    condition = "#p0 != null && #result == true",
	    beforeInvocation = false
	)
	public boolean updateFeedbackStatus(Long id, String status) {

	    if (id == null || id <= 0) {
	        throw new IllegalArgumentException("Invalid feedback ID");
	    }

	    if (status == null || status.isBlank()) {
	        throw new IllegalArgumentException("Status cannot be empty");
	    }

	    return feedbackRepository.findById(id)
	            .map(feedback -> {
	                feedback.setReadStatus(status);
	                return true;
	            })
	            .orElse(false);
	}
}
