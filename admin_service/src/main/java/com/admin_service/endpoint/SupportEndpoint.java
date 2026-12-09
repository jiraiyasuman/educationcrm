package com.admin_service.endpoint;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.admin_service.dto.PageResult;

public interface SupportEndpoint {

	public Pageable pageable(int page,int size)throws Exception;
	
	public <T> PageResult<T> page(Page<T> p)throws Exception;
}
