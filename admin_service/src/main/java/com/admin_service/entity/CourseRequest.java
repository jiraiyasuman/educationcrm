package com.admin_service.entity;

import java.math.BigDecimal;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record CourseRequest(@NotEmpty @Size(max=150) String name,
        @NotEmpty @Size(max=3000) String description,
        @NotEmpty @DecimalMin("0.00") @Digits(integer=10,fraction=2) BigDecimal originalPrice,
        @NotEmpty @DecimalMin("0.00") @Digits(integer=10,fraction=2) BigDecimal discountedPrice) {
    Course entity() {
        if (discountedPrice.compareTo(originalPrice)>0)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Discount exceeds original price");
        Course c=new Course(); c.setName(name); c.setDescription(description);
        c.setOriginalPrice(originalPrice); c.setDiscountedPrice(discountedPrice); return c;
    }
}
