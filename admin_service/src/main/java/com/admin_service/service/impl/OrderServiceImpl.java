package com.admin_service.service.impl;
import com.admin_service.entity.*;
import com.admin_service.repository.*;
import com.admin_service.dto.*;
import com.admin_service.config.SwrCache;

import java.util.*;
import java.time.*;
import java.math.BigDecimal;
import org.springframework.data.domain.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import com.admin_service.service.*;
import com.admin_service.service.client.UserServiceClient;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.*;
import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public class OrderServiceImpl implements OrderService {
    private final SwrCache cache;
    private final EmployeeOrdersRepository repo;
    private final EmployeeRepository employees;
    private final UserServiceClient client;
    
    /**
	 * @param cache
	 * @param repo
	 * @param employees
	 * @param client
	 */
    @Autowired
	public OrderServiceImpl(SwrCache cache, EmployeeOrdersRepository repo, EmployeeRepository employees,
			UserServiceClient client) {
		super();
		this.cache = cache;
		this.repo = repo;
		this.employees = employees;
		this.client = client;
	}
	@Override
    @Transactional
    public void assignOrder(String orderId,String email) {
        cache.invalidate("assignments"); cache.invalidate("sales"); employees.findByEmail(email).orElseThrow(); if(!client.orderExists(orderId)) throw new NoSuchElementException("Order not found"); if(!repo.existsByOrderIdAndEmployeeEmail(orderId,email)){ EmployeeOrders e=new EmployeeOrders(); e.setOrderId(orderId); e.setEmployeeEmail(email); repo.save(e); }
    }
    @Override
    @Transactional(readOnly = true)
    public List<EmployeeOrders> getEmployeeOrders(String email) {
        return cache.get("assignments",email,cache.list(EmployeeOrders.class),()->repo.findByEmployeeEmail(email),false);
    }
}
