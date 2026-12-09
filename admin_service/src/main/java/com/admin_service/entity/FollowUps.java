package com.admin_service.entity;

import java.time.LocalDateTime;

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
@Table(name="follow_ups")
@Getter
@Setter
@NoArgsConstructor
public class FollowUps extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private Long id;
	@Column(name="phone_number",nullable = false,length = 10)
	private String phoneNumber;
	@Column(name="follow_up_date",nullable = false)
	private LocalDateTime followUpDate;
	@Column(name="employee_email",length = 150)
	private String employeeEmail;
	
	/**
	 * 
	 */
	public FollowUps() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public LocalDateTime getFollowUpDate() {
		return followUpDate;
	}
	public void setFollowUpDate(LocalDateTime followUpDate) {
		this.followUpDate = followUpDate;
	}
	public String getEmployeeEmail() {
		return employeeEmail;
	}
	public void setEmployeeEmail(String employeeEmail) {
		this.employeeEmail = employeeEmail;
	}
	public FollowUps(LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy, String updatedBy, long version,
			Long id, String phoneNumber, LocalDateTime followUpDate, String employeeEmail) {
		super(createdAt, updatedAt, createdBy, updatedBy, version);
		this.id = id;
		this.phoneNumber = phoneNumber;
		this.followUpDate = followUpDate;
		this.employeeEmail = employeeEmail;
	}
	@Override
	public String toString() {
		return "FollowUps [id=" + id + ", phoneNumber=" + phoneNumber + ", followUpDate=" + followUpDate
				+ ", employeeEmail=" + employeeEmail + "]";
	}
	
}
