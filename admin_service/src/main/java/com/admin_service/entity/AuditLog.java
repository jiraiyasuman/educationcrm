package com.admin_service.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="audit_log")
public class AuditLog {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="audit_id",nullable = false)
	private Long auditId;
	@Column(name="entity_name",nullable = false)
	private String entityName;
	@Column(name="action",nullable = false)
	private String action;
	@Column(name = "changed_by")
	private String changedBy;
	@Column(name="change_time")
	private LocalDateTime changeTime;
	@Column(name = "detail")
	private String detail;
	public Long getAuditId() {
		return auditId;
	}
	public void setAuditId(Long auditId) {
		this.auditId = auditId;
	}
	public String getEntityName() {
		return entityName;
	}
	public void setEntityName(String entityName) {
		this.entityName = entityName;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public String getChangedBy() {
		return changedBy;
	}
	public void setChangedBy(String changedBy) {
		this.changedBy = changedBy;
	}
	public LocalDateTime getChangeTime() {
		return changeTime;
	}
	public void setChangeTime(LocalDateTime changeTime) {
		this.changeTime = changeTime;
	}
	public String getDetail() {
		return detail;
	}
	public void setDetail(String detail) {
		this.detail = detail;
	}
	public AuditLog(Long auditId, String entityName, String action, String changedBy, LocalDateTime changeTime,
			String detail) {
		super();
		this.auditId = auditId;
		this.entityName = entityName;
		this.action = action;
		this.changedBy = changedBy;
		this.changeTime = changeTime;
		this.detail = detail;
	}
	@Override
	public String toString() {
		return "AuditLog [auditId=" + auditId + ", entityName=" + entityName + ", action=" + action + ", changedBy="
				+ changedBy + ", changeTime=" + changeTime + ", detail=" + detail + "]";
	}
}
