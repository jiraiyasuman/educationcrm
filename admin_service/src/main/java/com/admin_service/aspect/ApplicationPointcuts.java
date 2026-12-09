package com.admin_service.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class ApplicationPointcuts {

	@Pointcut(
			"execution(public * com.user_service.service..*(..))"
			)
	public void serviceMethods() {
		
	}
	@Pointcut(
			"execution(public * com.user_service.repository..*(..))"
			)
	public void repositoryMethods() {}
	@Pointcut(
			"execution(public * com.user_service.controller..*(..))"
			)
	public void controllerMethods() {
		
	}
	@Pointcut("serviceMethods() || controllerMethods()")
	public void applicationMethods() {
		
	}
}
