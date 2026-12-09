package com.admin_service.controller;

import com.admin_service.service.*;
import com.admin_service.entity.*;
import com.admin_service.dto.*;
import com.admin_service.endpoint.FollowUpsEndpoint;

import java.util.*;
import java.time.*;
import java.math.BigDecimal;
import java.io.IOException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/admin")
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public class FollowUpsController implements FollowUpsEndpoint{
    private final FollowUpsService service;
    public FollowUpsController(FollowUpsService service) { this.service = service; }
    @GetMapping("/followups")
    @Override
    public List<FollowUps> list(@RequestParam("empEmail") String email,
            @RequestParam("followUpDate") @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.getMyFollowUps(email,date);
    }
    @Override
    @PutMapping("/followups/update")
    public ResponseEntity<Void> update(@Valid @RequestBody FollowUpRequest r) {
        FollowUps f=new FollowUps(); 
        f.setPhoneNumber(r.phoneNumber()); f.setEmployeeEmail(r.employeeEmail()); f.setFollowUpDate(r.followUpDate());
        service.addFollowUps(f); 
        return ResponseEntity.noContent().build();
    }
    @Override
    @DeleteMapping("/followups/delete")
    public ResponseEntity<Void> delete(@RequestParam("phoneNumber") String phone) {
        service.deleteByPhoneNumber(phone); 
        return ResponseEntity.noContent().build();
    }
}
