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
public class OrdersChartServiceImpl implements OrdersChartService {
    private final SwrCache cache;
    private final UserServiceClient client;
    
    /**
	 * @param cache
	 * @param client
	 */
    @Autowired
	public OrdersChartServiceImpl(SwrCache cache, UserServiceClient client) {
		super();
		this.cache = cache;
		this.client = client;
	}
	@Override
    
    public List<SalesRow> findCoursesAmountTotalSales() {
        return cache.get("sales","courseAmounts",cache.list(SalesRow.class),client::courseAmounts,true);
    }
    @Override
    
    public List<SalesRow> findCoursesSoldPerDay() {
        return cache.get("sales","dailySales",cache.list(SalesRow.class),client::dailySales,true);
    }
    @Override
    
    public List<SalesRow> findCoursesTotalSales() {
        return cache.get("sales","courseSales",cache.list(SalesRow.class),client::courseSales,true);
    }
}
