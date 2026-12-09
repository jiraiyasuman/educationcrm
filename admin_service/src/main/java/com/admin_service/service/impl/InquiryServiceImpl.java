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
public class InquiryServiceImpl implements InquiryService {
    private final SwrCache cache;
    private final InquiryRepository repo;
    
    /**
	 * @param cache
	 * @param repo
	 */@Autowired
	public InquiryServiceImpl(SwrCache cache, InquiryRepository repo) {
		super();
		this.cache = cache;
		this.repo = repo;
	}
	@Override
    @Transactional
    public Inquiry addNewInquiry(Inquiry inquiry) {
        cache.invalidate("inquiries"); inquiry.setId(null); if(inquiry.getStatus()==null) inquiry.setStatus(Status.PENDING); return repo.save(inquiry);
    }
    @Override
    @Transactional(readOnly = true)
    public List<Inquiry> findInquiriesUsingPhno(String phone) {
        return cache.get("inquiries",phone,cache.list(Inquiry.class),()->repo.findByPhoneNumber(phone),false);
    }
}
