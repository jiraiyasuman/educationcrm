package com.user_service.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user_service.endpoint.FeedbackEndpoint;
import com.user_service.entity.Feedback;
import com.user_service.service.FeedbackService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
@Tag(name="Feedback")
@RestController
@RequestMapping("/api/v1/user-service")
public class FeedbackController implements FeedbackEndpoint{

	private final FeedbackService feedbackService;
	
	/**
	 * @param feedbackService
	 */
	@Autowired
	public FeedbackController(FeedbackService feedbackService) {
		super();
		this.feedbackService = feedbackService;
	}

	@Override
	@PostMapping("/feedback")
	@PreAuthorize("hasAuthority('TOKEN_USER') and hasRole('USER')")
	public ResponseEntity<Void> submit(@Valid Feedback feedback) throws Exception {
		// TODO Auto-generated method stub
		LocalDateTime now = LocalDateTime.now(
		        ZoneId.of("Asia/Kolkata")
		).withNano(0);
		feedback.setDateOfFeedback(now);
		feedback.setTimeOfFeedback(now);
        feedback.setReadStatus("unread");
        feedbackService.sendFeedback(feedback);
        return ResponseEntity.status(HttpStatus.CREATED).build();
	}

}
