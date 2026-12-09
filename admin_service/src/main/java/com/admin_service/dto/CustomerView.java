package com.admin_service.dto;
import java.util.List;
import java.math.BigDecimal;
public record CustomerView(Long id,String name,String email,boolean banned) {}
