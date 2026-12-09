package com.admin_service.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="inquiry")
@Getter
@Setter
@NoArgsConstructor
public class Inquiry extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name="phone_number",nullable = false,length = 10)
	private String phoneNumber;
	@Column(name="name",nullable = false,length = 100)
	private String name;
	@Column(name="interested_course",nullable = false,length = 150)
	private String interestedCourse;
	@Column(name="discussion",nullable = false,length = 10000)
	private String discussion;
	@Column(name="inquiry_type",nullable = false,length = 50)
	private String inquiryType;
	@Column(name="call_type")
	private String callType;
	@Column(name="status",nullable = false,length = 150)
	private Status status;
	@Column(name="emp_email",nullable = false,length = 150)
	private String empEmail;
	@Column(name="date_of_enquiry",nullable = false,length = 150)
	private LocalDateTime dateOfEnquiry;
	@Column(name="time_of_enquiry",nullable = false,length = 150)
	private LocalDateTime timeOfEnquiry;
	@PrePersist
	public void beforeSave() {
		if(dateOfEnquiry == null) {
			dateOfEnquiry = LocalDateTime.now();
		}
		if(timeOfEnquiry == null) {
			timeOfEnquiry = LocalDateTime.now();
		}
	}
	
	/**
	 * 
	 */
	public Inquiry() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param createdAt
	 * @param updatedAt
	 * @param createdBy
	 * @param updatedBy
	 * @param version
	 */
	public Inquiry(LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy, String updatedBy, long version) {
		super(createdAt, updatedAt, createdBy, updatedBy, version);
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
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getInterestedCourse() {
		return interestedCourse;
	}
	public void setInterestedCourse(String interestedCourse) {
		this.interestedCourse = interestedCourse;
	}
	public String getDiscussion() {
		return discussion;
	}
	public void setDiscussion(String discussion) {
		this.discussion = discussion;
	}
	public String getInquiryType() {
		return inquiryType;
	}
	public void setInquiryType(String inquiryType) {
		this.inquiryType = inquiryType;
	}
	public String getCallType() {
		return callType;
	}
	public void setCallType(String callType) {
		this.callType = callType;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	public String getEmpEmail() {
		return empEmail;
	}
	public void setEmpEmail(String empEmail) {
		this.empEmail = empEmail;
	}
	public LocalDateTime getDateOfEnquiry() {
		return dateOfEnquiry;
	}
	public void setDateOfEnquiry(LocalDateTime dateOfEnquiry) {
		this.dateOfEnquiry = dateOfEnquiry;
	}
	public LocalDateTime getTimeOfEnquiry() {
		return timeOfEnquiry;
	}
	public void setTimeOfEnquiry(LocalDateTime timeOfEnquiry) {
		this.timeOfEnquiry = timeOfEnquiry;
	}
	public Inquiry(LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy, String updatedBy, long version,
			Long id, String phoneNumber, String name, String interestedCourse, String discussion, String inquiryType,
			String callType, Status status, String empEmail, LocalDateTime dateOfEnquiry, LocalDateTime timeOfEnquiry) {
		super(createdAt, updatedAt, createdBy, updatedBy, version);
		this.id = id;
		this.phoneNumber = phoneNumber;
		this.name = name;
		this.interestedCourse = interestedCourse;
		this.discussion = discussion;
		this.inquiryType = inquiryType;
		this.callType = callType;
		this.status = status;
		this.empEmail = empEmail;
		this.dateOfEnquiry = dateOfEnquiry;
		this.timeOfEnquiry = timeOfEnquiry;
	}
	@Override
	public String toString() {
		return "Inquiry [id=" + id + ", phoneNumber=" + phoneNumber + ", name=" + name + ", interestedCourse="
				+ interestedCourse + ", discussion=" + discussion + ", inquiryType=" + inquiryType + ", callType="
				+ callType + ", status=" + status + ", empEmail=" + empEmail + ", dateOfEnquiry=" + dateOfEnquiry
				+ ", timeOfEnquiry=" + timeOfEnquiry + "]";
	}
	
}
