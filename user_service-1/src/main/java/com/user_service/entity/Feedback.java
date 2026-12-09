package com.user_service.entity;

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
@Table(name = "feedback")
@Getter
@Setter
@NoArgsConstructor
public class Feedback extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	@Column(name = "user_name",nullable = false,length = 150)
	private String userEmail;
	@Column(name="user_feed_back",nullable = false,length = 3000)
	private String userFeedBack;
	@Column(name = "date_of_feedback",nullable = false,length = 150)
	private LocalDateTime dateOfFeedback;
	@Column(name="time_of_feedback",nullable = false,length = 150)
	private LocalDateTime timeOfFeedback;
	@Column(name="read_status",nullable = false,length = 150)
	private String readStatus;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public String getUserFeedBack() {
		return userFeedBack;
	}
	public void setUserFeedBack(String userFeedBack) {
		this.userFeedBack = userFeedBack;
	}
	public LocalDateTime getDateOfFeedback() {
		return dateOfFeedback;
	}
	public void setDateOfFeedback(LocalDateTime dateOfFeedback) {
		this.dateOfFeedback = dateOfFeedback;
	}
	public LocalDateTime getTimeOfFeedback() {
		return timeOfFeedback;
	}
	public void setTimeOfFeedback(LocalDateTime timeOfFeedback) {
		this.timeOfFeedback = timeOfFeedback;
	}
	public String getReadStatus() {
		return readStatus;
	}
	public void setReadStatus(String readStatus) {
		this.readStatus = readStatus;
	}
	
	public Feedback(LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy, String updatedBy, long version,
			Long id, String userEmail, String userFeedBack, LocalDateTime dateOfFeedback, LocalDateTime timeOfFeedback,
			String readStatus) {
		super(createdAt, updatedAt, createdBy, updatedBy, version);
		this.id = id;
		this.userEmail = userEmail;
		this.userFeedBack = userFeedBack;
		this.dateOfFeedback = dateOfFeedback;
		this.timeOfFeedback = timeOfFeedback;
		this.readStatus = readStatus;
	}
	@Override
	public String toString() {
		return "Feedback [id=" + id + ", userEmail=" + userEmail + ", userFeedBack=" + userFeedBack
				+ ", dateOfFeedback=" + dateOfFeedback + ", timeOfFeedback=" + timeOfFeedback + ", readStatus="
				+ readStatus + "]";
	}
}
