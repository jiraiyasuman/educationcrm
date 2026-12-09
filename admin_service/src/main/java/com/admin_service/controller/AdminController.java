package com.admin_service.controller;

import java.security.Principal;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.admin_service.endpoint.AdminEndpoint;
import com.admin_service.entity.StatusRequest;
import com.admin_service.service.AdminService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1/admin")
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public class AdminController implements AdminEndpoint{

	private final AdminService adminService;
	/**
	 * @param adminService
	 */
	@Autowired
	public AdminController(AdminService adminService) {
		super();
		this.adminService = adminService;
	}

	@PatchMapping("/accounts/{username}/status")
	@Override
	public ResponseEntity<Void> status(@PathVariable("username") String username,
            @Valid @RequestBody StatusRequest request) throws Exception {
		// TODO Auto-generated method stub
		adminService.updateAdminStatus(username, request.status());
        return ResponseEntity.noContent().build();
	}

	@Override
	public Map<String, String> me(Principal principal) throws Exception {
		// TODO Auto-generated method stub
		return Map.of("principal", principal.getName());
	}

}
