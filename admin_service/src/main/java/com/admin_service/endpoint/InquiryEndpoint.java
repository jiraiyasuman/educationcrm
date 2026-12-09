package com.admin_service.endpoint;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.admin_service.entity.Inquiry;
import com.admin_service.entity.InquiryRequest;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/admin-service/")
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public interface InquiryEndpoint {

	@GetMapping("/inquiries")
	public List<Inquiry> search(@RequestParam("phoneNumber") String phone)throws Exception;
	@PostMapping("/inquiries/create")
	public ResponseEntity<Inquiry> create(@Valid @RequestBody InquiryRequest inquiryRequest)throws Exception;
}
