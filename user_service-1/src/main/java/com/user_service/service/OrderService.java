package com.user_service.service;

import java.util.List;

import com.user_service.entity.Orders;

public interface OrderService {

	public void StoreUserOrder(Orders orders);
	public List<Orders> getOrderByEmail(String email);
}
