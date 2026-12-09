package com.admin_service.endpoint;

import java.time.LocalDate;
import java.util.List;

import org.springframework.aop.ThrowsAdvice;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.admin_service.dto.FollowUpsDto;
import com.admin_service.entity.FollowUpRequest;
import com.admin_service.entity.FollowUps;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/admin-service/")
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public interface FollowUpsEndpoint {

	@GetMapping("/followups")
	public List<FollowUps> list(@RequestParam("empEmail") String email,
			@RequestParam("followUpDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
			)throws Exception;
	@DeleteMapping("/followups/delete")
	public ResponseEntity<Void> delete(@RequestParam("phoneNumber") String phone)throws Exception;
	@PutMapping("/followups/update")
	public ResponseEntity<Void> update(@Valid @RequestBody FollowUpRequest r)throws Exception;
}
