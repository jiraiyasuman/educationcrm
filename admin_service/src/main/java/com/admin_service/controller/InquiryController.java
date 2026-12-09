package com.admin_service.controller;

import com.admin_service.service.*;
import com.admin_service.entity.*;
import com.admin_service.dto.*;
import com.admin_service.endpoint.InquiryEndpoint;

import java.util.*;
import java.time.*;
import java.math.BigDecimal;
import java.io.IOException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/admin/inquiries")
@PreAuthorize("hasAnyRole('ADMIN','SERVICE_ADMIN')")
public class InquiryController implements InquiryEndpoint{
    private final InquiryService service;
    @Autowired
    public InquiryController(InquiryService service) { 
    	this.service = service; 
    	}
    @Override
    @GetMapping 
    public List<Inquiry> search(@RequestParam("phoneNumber") String phone) { return service.findInquiriesUsingPhno(phone); }
    @PostMapping public ResponseEntity<Inquiry> create(@Valid @RequestBody InquiryRequest r) {
        Inquiry i=new Inquiry(); i.setPhoneNumber(r.phoneNumber()); i.setName(r.name()); i.setInterestedCourse(r.interestedCourse());
        i.setDiscussion(r.discussion()); i.setInquiryType(r.inquiryType()); i.setCallType(r.callType()); i.setStatus(r.status()); i.setEmpEmail(r.empEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addNewInquiry(i));
    }
}
