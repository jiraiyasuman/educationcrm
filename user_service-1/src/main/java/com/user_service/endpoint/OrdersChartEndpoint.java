package com.user_service.endpoint;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user_service.entity.ChartPoint;
import com.user_service.entity.Charts;
import com.user_service.service.OrdersChartService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "OrdersChartEndpoint", description = "OrdersChart by user")
@RequestMapping("/api/v1/user-service/")
public interface OrdersChartEndpoint {
	
	@Operation(summary = "Get chart details")
	@GetMapping
	public ResponseEntity<Charts> charts();
}
