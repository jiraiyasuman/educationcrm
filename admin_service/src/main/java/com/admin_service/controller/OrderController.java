package com.admin_service.controller;

import com.admin_service.service.*;
import com.admin_service.entity.*;
import com.admin_service.dto.*;
import com.admin_service.endpoint.OrderEnpoint;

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
@RequestMapping("/api/v1/admin/orders")
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public class OrderController implements OrderEnpoint{
    private final OrderService service;
    @Autowired
    public OrderController(OrderService service) {
    	this.service = service; 
    	}
    @Override
    @PostMapping("/assignments") 
    public ResponseEntity<Void> assign(@Valid @RequestBody AssignmentRequest r) {
        service.assignOrder(r.orderId(),r.employeeEmail()); return ResponseEntity.noContent().build();
    }
    @Override
    @GetMapping("/assignments") 
    public List<EmployeeOrders> assignments(@RequestParam("employeeEmail") String email) {
        return service.getEmployeeOrders(email);
    }
}
