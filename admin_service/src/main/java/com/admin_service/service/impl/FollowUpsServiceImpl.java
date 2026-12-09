package com.admin_service.service.impl;

import java.time.LocalDate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.admin_service.config.SwrCache;
import com.admin_service.entity.FollowUps;
import com.admin_service.repository.FollowUpsRepository;
import com.admin_service.service.FollowUpsService;

@Service
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public class FollowUpsServiceImpl
        implements FollowUpsService {

    private static final String CACHE_REGION = "followups";

    private final SwrCache cache;

    private final FollowUpsRepository repo;

    public FollowUpsServiceImpl(
            SwrCache cache,
            FollowUpsRepository repo) {

        this.cache = cache;
        this.repo = repo;
    }

    @Override
    @Transactional
    public void addFollowUps(FollowUps input) {

        Objects.requireNonNull(input, "Follow-up is required");

        Objects.requireNonNull(
                input.getPhoneNumber(),
                "Phone number is required");

        Objects.requireNonNull(
                input.getFollowUpDate(),
                "Follow-up date is required");

        FollowUps followUp = repo
                .findByPhoneNumber(input.getPhoneNumber())
                .orElseGet(() -> input);

        followUp.setPhoneNumber(input.getPhoneNumber());

        followUp.setFollowUpDate(input.getFollowUpDate());

        if (followUp.getId() == null) {

            followUp.setEmployeeEmail(
                    input.getEmployeeEmail());
        }

        repo.save(followUp);

        cache.invalidate(CACHE_REGION);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FollowUps> getMyFollowUps(
            String email,
            LocalDate date) {

        Objects.requireNonNull(email, "Email is required");

        Objects.requireNonNull(date, "Date is required");

        LocalDateTime start = date.atStartOfDay();

        LocalDateTime end = date
                .plusDays(1)
                .atStartOfDay();

        String cacheKey = email + ":" + date;

        return cache.<List<FollowUps>>get(
                CACHE_REGION,
                cacheKey,
                cache.list(FollowUps.class),
                () -> repo.findMyFollowUps(
                        email, start, end),
                false
        );
    }

    @Override
    @Transactional
    public void deleteByPhoneNumber(String phone) {

        repo.findByPhoneNumber(phone)
            .ifPresent(followUp -> {

                repo.delete(followUp);

                cache.invalidate(CACHE_REGION);
            });
    }
}