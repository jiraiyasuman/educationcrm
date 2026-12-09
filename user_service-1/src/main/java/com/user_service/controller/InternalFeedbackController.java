package com.user_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.user_service.endpoint.InternalFeedbackEndpoint;
import com.user_service.entity.Feedback;
import com.user_service.service.FeedbackService;

@RestController
@RequestMapping("/api/v1/user-service")
@PreAuthorize("hasRole('SERVICE_ADMIN')")
public class InternalFeedbackController implements InternalFeedbackEndpoint{
	private final FeedbackService feedbackService;
	/**
	 * @param feedbackService
	 */
	@Autowired
	public InternalFeedbackController(FeedbackService feedbackService) {
		super();
		this.feedbackService = feedbackService;
	}

	@Override
	@GetMapping("/internal/feedback")
	public ResponseEntity<Page<Feedback>> list(@RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="4") int size) throws Exception {
		// TODO Auto-generated method stub
		if (page < 0 || size < 1 || size > 100) return ResponseEntity.badRequest().build();
        return ResponseEntity.ok(feedbackService.getAllFeedbacksByPagination(PageRequest.of(page,size)));
	}

	@Override
	@GetMapping("/internal/feedback/{id}")
	public ResponseEntity<Feedback> details(Long id) throws Exception {
		// TODO Auto-generated method stub
		return ResponseEntity.ok(feedbackService.getFeedback(id));
	}

	@Override
	@PatchMapping("/internal/feedback/{id}/status")
	public ResponseEntity<Void> update(Long id, String state) throws Exception {
		// TODO Auto-generated method stub
		if (!"read".equals(state) && !"unread".equals(state)) return ResponseEntity.badRequest().build();
        return feedbackService.updateFeedbackStatus(id,state) ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
	}

}
