package com.user_service.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.user_service.entity.Orders;
import com.user_service.repository.OrdersRepository;
import com.user_service.service.OrderService;
@Service
public class OrderServiceImpl implements OrderService{
	private final OrdersRepository ordersRepository;
	/**
	 * @param ordersRepository
	 */
	@Autowired
	public OrderServiceImpl(OrdersRepository ordersRepository) {
		super();
		this.ordersRepository = ordersRepository;
	}
	@Override
	@Transactional
	@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
	@CacheEvict(cacheNames = {"orders","orderCharts"},allEntries = true)
	public void StoreUserOrder(Orders orders) {
		// TODO Auto-generated method stub
		ordersRepository.save(orders);
	}
	@Override
	@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN') or (hasRole('USER') and #p0 == authentication.name)")
	@Cacheable(cacheNames = "orders",key = "#p0",sync = true)
	public List<Orders> getOrderByEmail(String email) {
		// TODO Auto-generated method stub
		return ordersRepository.findByUserEmail(email);
	}	
}
