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

import com.admin_service.dto.CustomerView;
import com.admin_service.dto.PageResult;
import com.admin_service.entity.BanRequest;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/admin-service/")
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public interface CustomerEndpoint {
	@GetMapping("/customers")
	public PageResult<CustomerView> list(@RequestParam(name="page",defaultValue = "20")int size)throws Exception;
	@GetMapping("/by-email")
	public CustomerView detail(@RequestParam("email") String email)throws Exception;
	@PatchMapping("/{id}/ban")
	public ResponseEntity<Void> ban(@PathVariable("id") Long id, @Valid @RequestBody BanRequest r)throws Exception;
}
