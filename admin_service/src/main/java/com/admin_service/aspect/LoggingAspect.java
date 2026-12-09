package com.admin_service.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
@Order(1)
public class LoggingAspect {
	Logger log = LoggerFactory.getLogger(LoggingAspect.class);
	
	@Before(
			"com.user_service.aspect.ApplicationPointcuts.applicationMethods()"
			)
	public void logMethodEntry(JoinPoint joinPoint) {
		String methodName = joinPoint.getSignature().toShortString();
		log.info("METHOD START | method={}",methodName);
	}
	@AfterReturning(pointcut = "com.user_service.aspect.ApplicationPointcuts.applicationMethods()")
	public void logSuccessfulExecution(JoinPoint joinPoint) {
		log.info("METHOD SUCCESS | method={}",joinPoint.getSignature().toShortString());
	}
	
	@After(
			"com.user_service.aspect.ApplicationPointcuts.applicationMethods()"
			)
	public void logMethodExit(JoinPoint joinPoint) {
		log.info("METHOD END | method={}");
		joinPoint.getSignature().toShortString();
	}
}