package com.admin_service.dto;
import com.admin_service.entity.Employee;
public record EmployeeView(Long id,String name,String email,String phoneNumber,String city) {
 public static EmployeeView from(Employee e){return new EmployeeView(e.getId(),e.getName(),e.getEmail(),e.getPhoneNumber(),e.getCity());}
}
