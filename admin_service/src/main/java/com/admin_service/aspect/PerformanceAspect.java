package com.admin_service.aspect;

import java.util.concurrent.TimeUnit;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import io.micrometer.core.instrument.Timer;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
@Order(2)
public class PerformanceAspect {

	private Logger log = LoggerFactory.getLogger(PerformanceAspect.class);
	private final MeterRegistry meterRegistry;
	@Value("${app.aop.slow-method-threshold-ms:1000}")
	private long slowMethodThreshold;
	/**
	 * @param meterRegistry
	 * @param slowMethodThreshold
	 */
	@Autowired
	public PerformanceAspect(MeterRegistry meterRegistry, long slowMethodThreshold) {
		super();
		this.meterRegistry = meterRegistry;
		this.slowMethodThreshold = slowMethodThreshold;
	}
	
	@Around("com.user_service.aspect.ApplicationPointcuts.serviceMethods()")
	public Object monitorExecutionTime(
			ProceedingJoinPoint proceedingJoinPoint
			)throws Throwable{
		long startTime = System.nanoTime();
		String className = proceedingJoinPoint.getSignature()
				.getDeclaringType()
				.getSimpleName();
		String methodName = proceedingJoinPoint.getSignature().getName();
		String
		outcome = "success";
		try {
			return proceedingJoinPoint.proceed();
		}catch (Throwable e) {
			// TODO: handle exception
			outcome = " Failure";
			throw e;
		}finally {
			long duration = System.nanoTime()-startTime;
			long executionTime = TimeUnit.NANOSECONDS.toMillis(duration);
			Timer.builder("crm.service.execution")
			.description("Service method execution time")
			.tag("class",className)
			.tag("method",methodName)
			.tag("outcome",outcome)
			.register(meterRegistry)
			.record(duration,TimeUnit.NANOSECONDS);
		
		if(executionTime >= slowMethodThreshold) {
			log.warn("SLOW METHOD | class={} | method={} | duration={}ms",className,methodName,executionTime);
		}else {
			log.debug("PERFORMANCE | class={} | method={} | duration={}ms");
		}
	}
	}
}