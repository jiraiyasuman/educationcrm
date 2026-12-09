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
public class AdminServiceImpl implements AdminService {
    private final AdminLoginRepository repo;
    
    /**
	 * @param repo
	 */
    @Autowired
	public AdminServiceImpl(AdminLoginRepository repo) {
		super();
		this.repo = repo;
	}

	@Override
    @Transactional
    public void updateAdminStatus(String username,AdminStatus status) {
        AdminLogin a=repo.findByUsername(username).orElseThrow(); a.setStatus(Objects.requireNonNull(status)); if(status==AdminStatus.BANNED) a.setEnable(false); repo.save(a);
    }
}
