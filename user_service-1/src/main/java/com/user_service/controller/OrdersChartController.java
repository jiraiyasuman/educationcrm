package com.user_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import com.user_service.endpoint.OrdersChartEndpoint;
import com.user_service.entity.ChartPoint;
import com.user_service.entity.Charts;
import com.user_service.service.OrdersChartService;

public class OrdersChartController implements OrdersChartEndpoint{

	private final OrdersChartService ordersChartService;
	

	/**
	 * @param ordersChartService
	 */
	@Autowired
	public OrdersChartController(OrdersChartService ordersChartService) {
		super();
		this.ordersChartService = ordersChartService;
	}
	@Override
	@GetMapping
    public ResponseEntity<Charts> charts() {
        return ResponseEntity.ok(new Charts(points(ordersChartService.findCourseSoldPerDay()),
                points(ordersChartService.findCoursesTotalSales()), points(ordersChartService.findCoursesAmountTotalSales())));
    }
    private List<ChartPoint> points(List<Object[]> rows) {
        return rows.stream().map(row -> new ChartPoint(String.valueOf(row[0]), (Number) row[1])).toList();
    }

}
