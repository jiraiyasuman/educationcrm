package com.user_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user_service.endpoint.InternalOrderEndpoint;
import com.user_service.entity.Orders;
import com.user_service.service.OrderService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/v1/user-service/")
@PreAuthorize("hasRole('SERVICE_ADMIN')")
public class InternalOrderController implements InternalOrderEndpoint{
	private final OrderService orderService;
	/**
	 * @param orderService
	 */
	@Autowired
	public InternalOrderController(OrderService orderService) {
		super();
		this.orderService = orderService;
	}
	@Override
	@GetMapping("/internal/orders")
	public ResponseEntity<List<Orders>> orders(String email) {
		// TODO Auto-generated method stub
		return ResponseEntity.ok(orderService.getOrderByEmail(email));
	}
	@Override
	@PostMapping("/internal/orders/post")
	public ResponseEntity<Void> create(@Valid Orders order) {
		// TODO Auto-generated method stub
		orderService.StoreUserOrder(order);
        return ResponseEntity.status(HttpStatus.CREATED).build();
	}
}
