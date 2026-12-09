package com.admin_service.controller;

import com.admin_service.service.*;
import com.admin_service.entity.*;
import com.admin_service.exception.FeedbackControllerException;
import com.admin_service.dto.*;
import com.admin_service.endpoint.FeedbackEndpoint;

import java.util.*;
import java.time.*;
import java.math.BigDecimal;
import java.io.IOException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/admin/")
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public class FeedbackController implements FeedbackEndpoint{
    private final FeedbackService service;
    private SupportController supportController;
    @Autowired
    /**
	 * @param service
	 * @param supportController
	 */
	public FeedbackController(FeedbackService service, SupportController supportController) {
		super();
		this.service = service;
		this.supportController = supportController;
	}
	
    @Override
    @GetMapping("/feedback")
    public PageResult<FeedbackView> list(@RequestParam(name="page",defaultValue="0") int page,@RequestParam(name="size",defaultValue="20") int size) throws Exception {
        try {
			return service.getAllFeedbacksByPagination(supportController.pageable(page,size));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			 
			throw new FeedbackControllerException("Error Message"+e);
		}
    }
    @Override
    @PatchMapping("/feedback/{id}/status") 
    public ResponseEntity<Void> update(@PathVariable("id") Long id,@Valid @RequestBody ReadRequest r) {
        return service.updateFeedbackStatus(id,r.status()) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
