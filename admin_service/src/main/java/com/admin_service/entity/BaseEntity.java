package com.admin_service.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Version;

@MappedSuperclass
public abstract class BaseEntity {

	@Column(name="created_at",nullable = false)
	private LocalDateTime createdAt;
	@Column(name="updated_at",nullable = false)
	private LocalDateTime updatedAt;
	@Column(name="created_by",nullable = false)
	private String createdBy;
	@Column(name="updated_by")
	private String updatedBy;
	@Version
	private long version;
	
	/**
	 * 
	 */
	public BaseEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	@PrePersist
	public void onCreate() {
		if(createdAt==null) {
			createdAt = LocalDateTime.now();
		}
		updatedAt = createdAt;
	}
	@PreUpdate
	public void onUpdate() {
		updatedAt = LocalDateTime.now();
	}
	@Override
	public String toString() {
		return "BaseEntity [createdAt=" + createdAt + ", updatedAt=" + updatedAt + ", createdBy=" + createdBy
				+ ", updatedBy=" + updatedBy + ", version=" + version + "]";
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public long getVersion() {
		return version;
	}
	public void setVersion(long version) {
		this.version = version;
	}
	public BaseEntity(LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy, String updatedBy,
			long version) {
		super();
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.createdBy = createdBy;
		this.updatedBy = updatedBy;
		this.version = version;
	}	
}
