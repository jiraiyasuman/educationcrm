package com.admin_service.dto;
import java.util.List;
import java.math.BigDecimal;
public record SalesRow(String label,BigDecimal amount,long count) {}
