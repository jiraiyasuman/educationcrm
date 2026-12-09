package com.admin_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.admin_service.dto.EmployeeView;
import com.admin_service.dto.PageResult;
import com.admin_service.endpoint.EmployeeEndpoint;
import com.admin_service.entity.EmployeeRequest;
import com.admin_service.entity.EmployeeUpdate;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1/admin-service/employees")
public class EmployeeController implements EmployeeEndpoint{

	@Override
	public PageResult<EmployeeView> list(int page, int size) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public EmployeeView detail(String email) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ResponseEntity<EmployeeView> create(@Valid EmployeeRequest employeeRequest) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public EmployeeView update(Long id, @Valid EmployeeUpdate employeeUpdate) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ResponseEntity<Void> delete(String email) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

}
