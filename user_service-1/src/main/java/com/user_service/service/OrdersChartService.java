package com.user_service.service;

import java.util.List;

public interface OrdersChartService {
	public List<Object[]> findCoursesAmountTotalSales();
	
	public List<Object[]> findCourseSoldPerDay();
	
	public List<Object[]> findCoursesTotalSales();
}
