package com.user_service.mapper;

import org.mapstruct.Mapper;

import com.user_service.dto.AuditLogDto;
import com.user_service.entity.AuditLog;

@Mapper(componentModel = "cdi")
public interface AuditLogMapper {

	public AuditLog mapToAuditLog(AuditLogDto auditLogDto);
	public AuditLogDto mapToAuditLogDto(AuditLog auditLog);
}
