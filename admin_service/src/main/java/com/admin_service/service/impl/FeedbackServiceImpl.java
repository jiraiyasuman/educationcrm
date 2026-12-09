package com.admin_service.service.impl;
import com.admin_service.entity.*;

import com.admin_service.repository.*;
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
public class FeedbackServiceImpl implements FeedbackService {
    private final UserServiceClient client;
    
    /**
	 * @param client
	 */
    @Autowired
	public FeedbackServiceImpl(UserServiceClient client) {
		super();
		this.client = client;
	}
	@Override
    
    public PageResult<FeedbackView> getAllFeedbacksByPagination(Pageable p) {
        return client.feedback(p.getPageNumber(),p.getPageSize());
    }
    @Override
    
    public boolean updateFeedbackStatus(Long id,String status) {
        return client.feedbackStatus(id,status);
    }
}
