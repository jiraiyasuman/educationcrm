package com.admin_service.service.client;
import com.admin_service.dto.*;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
@FeignClient(name="USER-SERVICE", path="/internal/admin")
public interface UserServiceClient {
 @GetMapping("/customers") 
 PageResult<CustomerView> customers(@RequestParam("page") int page,@RequestParam("size") int size);
 @GetMapping("/customers/by-email") 
 CustomerView customer(@RequestParam("email") String email);
 @PatchMapping("/customers/{id}/ban") 
 void ban(@PathVariable("id") Long id,@RequestParam("banned") boolean banned);
 @GetMapping("/feedback") 
 PageResult<FeedbackView> feedback(@RequestParam("page") int page,@RequestParam("size") int size);
 @PatchMapping("/feedback/{id}/status") 
 boolean feedbackStatus(@PathVariable("id") Long id,@RequestParam("status") String status);
 @GetMapping("/orders/{id}/exists") 
 boolean orderExists(@PathVariable("id") String id);
 @GetMapping("/sales/employees/total") 
 BigDecimal totalEmployeeSales();
 @GetMapping("/sales/employees") 
 List<SalesRow> employeeSales();
 @GetMapping("/sales/courses/amounts") 
 List<SalesRow> courseAmounts();
 @GetMapping("/sales/courses/daily") 
 List<SalesRow> dailySales();
 @GetMapping("/sales/courses") 
 List<SalesRow> courseSales();
}