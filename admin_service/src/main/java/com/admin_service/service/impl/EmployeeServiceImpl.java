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
public class EmployeeServiceImpl implements EmployeeService {
    private final SwrCache cache;
    private final EmployeeRepository repo;
    private final PasswordEncoder encoder;
    
    /**
	 * @param cache
	 * @param repo
	 * @param encoder
	 */
    @Autowired
	public EmployeeServiceImpl(SwrCache cache, EmployeeRepository repo, PasswordEncoder encoder) {
		super();
		this.cache = cache;
		this.repo = repo;
		this.encoder = encoder;
	}
	@Override
    @Transactional(readOnly = true)
    public boolean loginEmpService(String email,String password) {
        return repo.findByEmail(email).map(e -> encoder.matches(password,e.getPassword())).orElse(false);
    }
    @Override
    @Transactional
    public EmployeeView addEmployee(Employee e) {
        cache.invalidate("employees");
        e.setId(null);
        e.setPassword(encoder.encode(e.getPassword())); 
        return EmployeeView.from(repo.save(e));
    }
    @Override
    @Transactional(readOnly = true)
    public EmployeeView getEmployeeDetails(String email) {
        return cache.get("employees",email,cache.type(EmployeeView.class),()->EmployeeView.from(repo.findByEmail(email).orElseThrow()),false);
    }
    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeView> getAllEmployeeDetailsByPagination(Pageable pageable) {
        return repo.findAll(pageable).map(EmployeeView::from);
    }
    @Override
    @Transactional
    public EmployeeView updateEmployeeDetails(Long id,Employee input) {
        cache.invalidate("employees"); Employee e=repo.findById(id).orElseThrow(); e.setName(input.getName()); e.setCity(input.getCity()); e.setPhoneNumber(input.getPhoneNumber()); return EmployeeView.from(repo.save(e));
    }
    @Override
    @Transactional
    public void deleteEmployeeDetails(String email) {
        cache.invalidate("employees"); repo.delete(repo.findByEmail(email).orElseThrow());
    }
}
