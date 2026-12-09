package com.admin_service.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.bouncycastle.jcajce.provider.asymmetric.Falcon;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course extends BaseEntity{	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name="name",nullable = false,length = 150)
	private String name;
	@Column(name = "description", nullable = false,length = 3000)
	private String description;
	@Column(name="original_price",nullable = false,precision = 12, scale = 2)
	private BigDecimal originalPrice;
	@Column(name="discounted_price",nullable = false,precision = 12,scale = 2)
	private BigDecimal discountedPrice;
	@Column(name="image_url",nullable = false,length = 10000)
	private String imageUrl;
	public Course(LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy, String updatedBy, long version,
			Long id, String name, String description, BigDecimal originalPrice, BigDecimal discountedPrice,
			String imageUrl) {
		super(createdAt, updatedAt, createdBy, updatedBy, version);
		this.id = id;
		this.name = name;
		this.description = description;
		this.originalPrice = originalPrice;
		this.discountedPrice = discountedPrice;
		this.imageUrl = imageUrl;
	}
	
	/**
	 * 
	 */
	public Course() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Course(LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy, String updatedBy, long version) {
		super(createdAt, updatedAt, createdBy, updatedBy, version);
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public BigDecimal getOriginalPrice() {
		return originalPrice;
	}
	public void setOriginalPrice(BigDecimal originalPrice) {
		this.originalPrice = originalPrice;
	}
	public BigDecimal getDiscountedPrice() {
		return discountedPrice;
	}
	public void setDiscountedPrice(BigDecimal discountedPrice) {
		this.discountedPrice = discountedPrice;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	
}
