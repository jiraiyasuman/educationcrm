package com.admin_service.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.admin_service.dto.PageResult;
import com.admin_service.endpoint.SupportEndpoint;
@RestController
public class SupportController implements SupportEndpoint{

	@Override
	public Pageable pageable(int page, int size) throws Exception{
		// TODO Auto-generated method stub
		if(page<0 || size<1 || size>100) 
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid page or size (1-100)");
        return PageRequest.of(page,size);
	}

	@Override
	public <T> PageResult<T> page(Page<T> p) throws Exception {
		// TODO Auto-generated method stub
		return new PageResult<>(p.getContent(),p.getTotalElements(),p.getNumber(),p.getSize());
	}

}
