package com.admin_service.aspect;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.*;
import org.springframework.stereotype.Component;

import com.admin_service.aspect.annotation.Auditable;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
@Aspect
@Component
public class SecurityAuditAspect {
private final Logger log = LoggerFactory.getLogger(getClass());
@Around(
		        value = "@annotation(auditable)",
		        argNames = "joinPoint,auditable"
		    )
		    public Object auditSecurity(
		            ProceedingJoinPoint joinPoint,
		            Auditable auditable) throws Throwable {

		        Authentication authentication =
		            SecurityContextHolder
		                .getContext()
		                .getAuthentication();

		        String userId = "anonymous";

		        String username = "anonymous";

		        Object authorities = "[]";

		        if (authentication instanceof JwtAuthenticationToken jwt
		                && jwt.isAuthenticated()) {

		            userId = jwt.getToken().getSubject();

		            username = jwt.getName();

		            authorities = jwt.getAuthorities();
		        }

		        String action = auditable.action();

		        String methodName =
		            joinPoint.getSignature().toShortString();

		        log.info(
		            "AUDIT ATTEMPT | userId={} | username={} | action={} | roles={} | method={}",
		            userId,
		            username,
		            action,
		            authorities,
		            methodName
		        );

		        try {

		            Object result = joinPoint.proceed();

		            log.info(
		                "AUDIT SUCCESS | userId={} | action={}",
		                userId,
		                action
		            );

		            return result;

		        } catch (AccessDeniedException exception) {

		            log.warn(
		                "AUDIT DENIED | userId={} | action={}",
		                userId,
		                action
		            );

		            throw exception;

		        } catch (Throwable exception) {

		            log.warn(
		                "AUDIT FAILURE | userId={} | action={} | exception={}",
		                userId,
		                action,
		                exception.getClass().getSimpleName()
		            );

		            throw exception;
		        }
		    }
}
