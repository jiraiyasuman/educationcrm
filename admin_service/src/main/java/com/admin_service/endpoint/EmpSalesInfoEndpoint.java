package com.admin_service.endpoint;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.admin_service.dto.SalesRow;

@RestController
@RequestMapping("/api/v1/admin-service/")
public interface EmpSalesInfoEndpoint {

	@GetMapping("/total")
	public Map<String, BigDecimal> total()throws Exception;
	
	public List<SalesRow> employees()throws Exception;

}
