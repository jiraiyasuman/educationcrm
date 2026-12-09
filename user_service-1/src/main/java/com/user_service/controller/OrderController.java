package com.user_service.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user_service.endpoint.OrderEndpoint;
import com.user_service.entity.Orders;
import com.user_service.service.OrderService;
@RestController
@RequestMapping("/api/v1/user-service/")
public class OrderController implements OrderEndpoint{
	private final OrderService orderService;
	/**
	 * @param orderService
	 */
	@Autowired
	public OrderController(OrderService orderService) {
		super();
		this.orderService = orderService;
	}
	@Override
	@GetMapping("/orders")
	@PreAuthorize("hasAuthority('TOKEN_USER') and hasRole('USER')")
	public ResponseEntity<List<Orders>> myOrders(Jwt jwt) {
		// TODO Auto-generated method stub
		return ResponseEntity.ok(orderService.getOrderByEmail(jwt.getSubject()));
	}
}
