package com.admin_service.endpoint;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.admin_service.dto.SalesRow;

@RestController
@RequestMapping("/api/v1/admin-service/")
public interface OrdersChartEndpoint {

	@GetMapping("/charts/amount")
	public List<SalesRow> amount()throws Exception;
	@GetMapping("/charts/daily")
	public List<SalesRow> daily()throws Exception;
	@GetMapping("/charts/courses")
	public List<SalesRow> courses()throws Exception;
}
