package com.admin_service.endpoint;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.admin_service.dto.FeedbackView;
import com.admin_service.dto.PageResult;
import com.admin_service.entity.ReadRequest;

@RestController
@RequestMapping("/api/v1/admin-service/")
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public interface FeedbackEndpoint {

	@GetMapping("/feedback")
	public PageResult<FeedbackView> list(@RequestParam(name="page",defaultValue = "0")int page,@RequestParam(name = "size",defaultValue = "20")int size)throws Exception;
	
	@PatchMapping("/feedback/{id}/status")
	public ResponseEntity<Void> update(@PathVariable("id") Long id,@RequestBody ReadRequest readRequest)throws Exception;
	
}
