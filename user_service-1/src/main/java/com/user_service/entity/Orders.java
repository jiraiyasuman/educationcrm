package com.user_service.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.bouncycastle.jcajce.provider.asymmetric.Falcon;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
public class Orders extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	@Column(name = "course_amount",nullable = false,precision = 12,scale = 2)
	private BigDecimal courseAmount;
	@Column(name = "user_email",nullable = false,unique = true)
	private String userEmail;
	@Column(name = "date_of_purchase",nullable = false)
	private LocalDateTime dateOfPurchase;
	@Column(name = "payment_id",nullable = false)
	private String paymentId;
	@Column(name = "order_id")
	private String orderId;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public BigDecimal getCourseAmount() {
		return courseAmount;
	}
	public void setCourseAmount(BigDecimal courseAmount) {
		this.courseAmount = courseAmount;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public LocalDateTime getDateOfPurchase() {
		return dateOfPurchase;
	}
	public void setDateOfPurchase(LocalDateTime dateOfPurchase) {
		this.dateOfPurchase = dateOfPurchase;
	}
	public String getPaymentId() {
		return paymentId;
	}
	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public Orders(LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy, String updatedBy, long version,
			Long id, BigDecimal courseAmount, String userEmail, LocalDateTime dateOfPurchase, String paymentId,
			String orderId) {
		super(createdAt, updatedAt, createdBy, updatedBy, version);
		this.id = id;
		this.courseAmount = courseAmount;
		this.userEmail = userEmail;
		this.dateOfPurchase = dateOfPurchase;
		this.paymentId = paymentId;
		this.orderId = orderId;
	}
	@Override
	public String toString() {
		return "Orders [id=" + id + ", courseAmount=" + courseAmount + ", userEmail=" + userEmail + ", dateOfPurchase="
				+ dateOfPurchase + ", paymentId=" + paymentId + ", orderId=" + orderId + "]";
	}
	
	
}
