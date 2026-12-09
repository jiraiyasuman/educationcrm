package com.admin_service.controller;

import com.admin_service.service.*;
import com.admin_service.entity.*;
import com.admin_service.dto.*;
import com.admin_service.endpoint.OrdersChartEndpoint;

import java.util.*;
import java.time.*;
import java.math.BigDecimal;
import java.io.IOException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/admin/charts")
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public class OrdersChartController implements OrdersChartEndpoint{
    private final OrdersChartService service;
    @Autowired
    public OrdersChartController(OrdersChartService service) { 
    	this.service = service; 
    	}
    @Override
    @GetMapping("/amount") 
    public List<SalesRow> amount() { return service.findCoursesAmountTotalSales(); }
    @Override
    @GetMapping("/daily") 
    public List<SalesRow> daily() { return service.findCoursesSoldPerDay(); }
    
    @Override
    @GetMapping("/courses") 
    public List<SalesRow> courses() { return service.findCoursesTotalSales(); }
}
