package com.admin_service.service.impl;
import com.admin_service.entity.*;

import com.admin_service.repository.*;
import com.admin_service.config.SwrCache;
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
public class EmpSalesInfoServiceImpl implements EmpSalesInfoService {
    private final SwrCache cache;
    private final UserServiceClient client;
    
    /**
	 * @param cache
	 * @param client
	 */
    @Autowired
	public EmpSalesInfoServiceImpl(SwrCache cache, UserServiceClient client) {
		super();
		this.cache = cache;
		this.client = client;
	}
	@Override
    
    public BigDecimal findTotalSalesByAllEmployees() {
        return cache.get("sales","total",cache.type(BigDecimal.class),client::totalEmployeeSales,true);
    }
    @Override
    
    public List<SalesRow> findTotalSalesByEachEmployee() {
        return cache.get("sales","employees",cache.list(SalesRow.class),client::employeeSales,true);
    }
}
