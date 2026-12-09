package com.admin_service.endpoint;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.admin_service.dto.EmployeeView;
import com.admin_service.dto.PageResult;
import com.admin_service.entity.EmployeeRequest;
import com.admin_service.entity.EmployeeUpdate;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/admin-service/")
public interface EmployeeEndpoint {

	@GetMapping("/employees")
	public PageResult<EmployeeView> list(@RequestParam(name="page",defaultValue ="0" ) int page, @RequestParam(name="size",defaultValue = "20")int size)throws Exception;
	@GetMapping("/employees/by-email")
	public EmployeeView detail(@RequestParam("email") String email)throws Exception;
	@PostMapping("/create")
	public ResponseEntity<EmployeeView> create(@Valid @RequestBody EmployeeRequest employeeRequest)throws Exception;
	@PutMapping("/{id}")
	public EmployeeView update(@PathVariable("id") Long id, @Valid @RequestBody EmployeeUpdate employeeUpdate)throws Exception;
	@DeleteMapping("/by-email")
	public ResponseEntity<Void> delete(@RequestParam("email") String email)throws Exception;
	
	
}