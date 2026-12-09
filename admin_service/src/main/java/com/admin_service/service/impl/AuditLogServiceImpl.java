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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.*;
import lombok.RequiredArgsConstructor;
@Service
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public class AuditLogServiceImpl implements AuditLogService {
    private final AuditLogRepository repo;
    
    /**
	 * @param repo
	 */
    @Autowired
	public AuditLogServiceImpl(AuditLogRepository repo) {
		super();
		this.repo = repo;
	}

	@Override
    @Transactional
    public void record(String entity,String action,String actor,String detail) {
        repo.save(new AuditLog(null,entity,action,actor,LocalDateTime.now(),detail));
    }
}
