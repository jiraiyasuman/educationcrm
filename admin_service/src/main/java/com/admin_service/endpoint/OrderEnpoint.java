package com.admin_service.endpoint;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.admin_service.dto.EmployeeOrdersDto;
import com.admin_service.entity.AssignmentRequest;
import com.admin_service.entity.EmployeeOrders;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/admin-service/")
public interface OrderEnpoint {

	@PostMapping("/orders/assign")
	public ResponseEntity<Void> assign(@Valid @RequestBody AssignmentRequest assignmentRequest)throws Exception;
	@GetMapping("/orders/assignments")
	public List<EmployeeOrders> assignments(@RequestParam("employeeEmail") String email)throws Exception;
	
}
