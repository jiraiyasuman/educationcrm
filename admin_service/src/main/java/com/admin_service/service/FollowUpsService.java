package com.admin_service.service;
import java.time.LocalDate;
import java.util.List;

import com.admin_service.entity.FollowUps;

public interface FollowUpsService {

    void addFollowUps(FollowUps input);

    List<FollowUps> getMyFollowUps(
            String email,
            LocalDate date);

    void deleteByPhoneNumber(String phone);
}