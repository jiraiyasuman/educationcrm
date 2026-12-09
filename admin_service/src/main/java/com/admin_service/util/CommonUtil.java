package com.admin_service.util;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import com.admin_service.config.security.MyUserDetails;
import com.admin_service.entity.AdminLogin;
import com.admin_service.handler.GenericResponse;

import jakarta.servlet.http.HttpServletRequest;

public class CommonUtil {

	public static ResponseEntity<?> createBuildResponse(Object data, HttpStatus status) {
		GenericResponse response = GenericResponse.builder().responseStatus(status).status("succes").message("succes")
				.data(data).build();
		return response.create();
	}

	public static ResponseEntity<?> createBuildResponseMessage(String message, HttpStatus status) {

		GenericResponse response = GenericResponse.builder().responseStatus(status).status("succes").message(message)
				.build();
		return response.create();
	}

	public static ResponseEntity<?> createErrorResponse(Object data, HttpStatus status) {

		GenericResponse response = GenericResponse.builder().responseStatus(status).status("failed").message("failed")
				.data(data).build();
		return response.create();
	}

	public static ResponseEntity<?> createErrorResponseMessage(String message, HttpStatus status) {

		GenericResponse response = GenericResponse.builder().responseStatus(status).status("failed").message(message)
				.build();
		return response.create();
	}

	public static String getUrl(HttpServletRequest request) {
		String apiUrl = request.getRequestURL().toString(); 
		apiUrl = apiUrl.replace(request.getServletPath(), "");
		return apiUrl;
	}

	public static AdminLogin getLoggedInUser() {
		try {
			MyUserDetails logUser = (MyUserDetails) SecurityContextHolder.getContext().getAuthentication()
					.getPrincipal();
			return logUser.getUser();
		} catch (Exception e) {
			throw e;
		}

	}

}
