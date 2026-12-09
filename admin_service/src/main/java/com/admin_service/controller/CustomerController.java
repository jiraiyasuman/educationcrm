package com.admin_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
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
import com.admin_service.service.CustomerService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1/admin-service/customers")
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public class CustomerController{
	
	private final CustomerService customerService;
	private SupportController supportController;
	/**
	 * @param customerService
	 */
	@Autowired
	public CustomerController(CustomerService customerService, SupportController supportController) {
		super();
		this.customerService = customerService;
		this.supportController = supportController;
	}
	@GetMapping("/")
	public PageResult<CustomerView> list(@RequestParam(name="page",defaultValue = "0") int page, @RequestParam(name="size",defaultValue = "20")int size )throws Exception{
		return customerService.getAllUserDetailsByPagination(supportController.pageable(page, size));
	}
	/**
	 * @param customerService
	 * @param supportController
	 */
	@GetMapping("/by-email")
	public CustomerView detail(@RequestParam("email") String email)throws Exception {
		return customerService.getCustomerDetails(email);
	}
	@PatchMapping("/ban/{id}")
	public ResponseEntity<Void> ban(@PathVariable("id") Long id, @Valid  @RequestBody BanRequest banRequest)throws Exception{
		customerService.updateUserBanStatus(id, banRequest.banned());
		return ResponseEntity.noContent().build();
	}
	

}
