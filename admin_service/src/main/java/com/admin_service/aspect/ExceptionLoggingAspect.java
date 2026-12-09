package com.admin_service.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect@Component@Slf4j@Order(3)
public class ExceptionLoggingAspect {

	Logger log = LoggerFactory.getLogger(ExceptionLoggingAspect.class);
	@AfterThrowing(
			pointcut = "com.user_service.aspect.ApplicationPointcuts.serviceMethods()"
			, throwing = "exception"
			)
	public void logException(JoinPoint joinPoint,Throwable exception) {
		String methodName = joinPoint.getSignature().toShortString();
		if(exception instanceof AccessDeniedException) {
			log.warn("ACCESS DENIED | method={}",methodName);
		return;
		}
		log.error("METHOD FAILED | method={} | exception");
	}
}