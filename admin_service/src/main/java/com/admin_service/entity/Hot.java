package com.admin_service.entity;

import java.util.function.Supplier;

import com.fasterxml.jackson.databind.JavaType;

public record Hot(
		String region,String key,JavaType type,Supplier<?> loader,long seen
		) {

}
