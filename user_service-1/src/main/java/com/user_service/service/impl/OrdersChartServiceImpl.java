package com.user_service.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import com.user_service.repository.OrdersChartRepository;
import com.user_service.service.OrdersChartService;
@Service
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public class OrdersChartServiceImpl implements OrdersChartService{
	private final OrdersChartRepository ordersChartRepository;
	/**
	 * @param ordersChartRepository
	 */
	@Autowired
	public OrdersChartServiceImpl(OrdersChartRepository ordersChartRepository) {
		super();
		this.ordersChartRepository = ordersChartRepository;
	}
	@Override
	@Cacheable(cacheNames = "orderCharts",key="'amount'",sync=true)
	public List<Object[]> findCoursesAmountTotalSales() {
		// TODO Auto-generated method stub
		return ordersChartRepository.findCoursesAmountTotalSales();
	}
	@Override
	@Cacheable(cacheNames = "orderCharts",key = "'daily'",sync = true)
	public List<Object[]> findCourseSoldPerDay() {
		// TODO Auto-generated method stub
		return ordersChartRepository.findCoursesSoldPerDay();
	}
	@Override
	@Cacheable(cacheNames = "orderCharts",key = "'course'",sync = true)
	public List<Object[]> findCoursesTotalSales() {
		// TODO Auto-generated method stub
		return ordersChartRepository.findCourseTotalSales();
	}
	
}
