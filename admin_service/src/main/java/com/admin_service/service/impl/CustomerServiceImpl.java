package com.admin_service.service.impl;
import com.admin_service.entity.*;

import com.admin_service.repository.*;
import com.admin_service.dto.*;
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
public class CustomerServiceImpl implements CustomerService {
    private final UserServiceClient client;
    
    /**
	 * @param client
	 */
    @Autowired
	public CustomerServiceImpl(UserServiceClient client) {
		super();
		this.client = client;
	}
	@Override
    
    public PageResult<CustomerView> getAllUserDetailsByPagination(Pageable p) {
        return client.customers(p.getPageNumber(),p.getPageSize());
    }
    @Override
    
    public CustomerView getCustomerDetails(String email) {
        return client.customer(email);
    }
    @Override
    
    public void updateUserBanStatus(Long id,boolean banned) {
        client.ban(id,banned);
    }
}
