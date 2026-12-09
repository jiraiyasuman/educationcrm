package com.admin_service.dto;
import java.util.List;
import java.math.BigDecimal;
public record PageResult<T>(List<T> content,long totalElements,int number,int size) {}
