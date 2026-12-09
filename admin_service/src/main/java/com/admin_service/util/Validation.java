package com.admin_service.util;

import java.util.LinkedHashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import com.admin_service.entity.AdminLogin;
import com.admin_service.entity.AdminStatus;
import com.admin_service.entity.Status;
import com.admin_service.exception.IllegalStatusException;
import com.admin_service.exception.PatternMismatchException;
@Component
public class Validation {

	Logger log = LoggerFactory.getLogger(Validation.class);
	Map<String, Object> error = new LinkedHashMap<>();
	public void userLoginValidation(AdminLogin user) {
		//------name validation--------------
		if(ObjectUtils.isEmpty(user.getName())) {
			error.put("name", "name field is empty or null");
			log.error("Validation{} : userLoginValidation{} : errorMessage : 'Name field is empty or null' ");
			throw new IllegalArgumentException("name field is empty or null");
		}else {
			if(user.getName().length() <3) {
				log.error("Validation{} : userLoginValidation{} : errorMessage : 'Name cannot be less than 3 alphabets'");
				error.put("name","name length min 3");
				throw new IllegalArgumentException("Name cannot be less than 3 characters");
			}
			if(user.getName().length()>100) {
				error.put("name", "name length max 100");
				log.error("Validation{} : userLoginValidation{}: errorMessage: 'Name field cannot be more than 100 alphabets'");
				throw new IllegalArgumentException("Name cannot be more than 100 alphabets");
			}
		}
		//--------username validation-----------------
		if(ObjectUtils.isEmpty(user.getUsername())) {
			log.error("Validation{} : userLoginValidation{} : errorMessage : 'Username field cannot be empty or null'");
			error.put("username","username field is empty or null");
			throw new IllegalArgumentException("Username field cannot be blank/null/empty space");
		}
		//-----------------mobile number---------
		if(ObjectUtils.isEmpty(user.getMobileNumber())) {
			log.error("Validation{} : userLoginValidation{} : errorMessage : 'Mobile Number cannot be blank space/'");
			error.put("mobile number", "mobile number field cannot be empty or null");
			throw new IllegalArgumentException("Mobile Number field cannot be empty or null");
		}else {
			if(!Constants.MONO_REGEX.matches(user.getMobileNumber())) {
				log.error("Validation{} : userLoginValidation{} : errorMessage : 'Mobile Number is not valid'");
				error.put("mobile number", "mobile number is not correct.");
				throw new PatternMismatchException("mobile number is not correct.");
			}
		}
		//-----------------------email--------------------------
		if(ObjectUtils.isEmpty(user.getEmail())) {
			log.error("Validation{} : userLoginValidation{} : errorMessage: 'Email cannot be null/empty/white-space'");
			error.put("email", "email parameter field cannot be empty or null or blank spaces");
			throw new IllegalArgumentException("Email cannot be empty or null or blank spaces");
		}else {
			if(!Constants.EMAIL_REGEX.matches(user.getEmail())) {
				log.error("Validation{}: userLoginValidation{} : errorMessage: 'Email pattern is not correct.'");
				error.put("email", "Email pattern is not correct");
				throw new PatternMismatchException("Email pattern is not correct");
			}
		}
		//--------------------password-----------------------------
		if(ObjectUtils.isEmpty(user.getPassword())) {
			log.error("Validation{}: userLoginValidation{} : errorMessage : 'Password cannot be null/empty/white-space'");
			error.put("Password", user.getPassword());
			throw new PatternMismatchException("Password cannot be null/empty/white-space");
		}else {
			if(!Constants.PASSWORD_REGEX.matches(user.getPassword())) {
				log.error("Validation{} : userLoginValidation{} : errorMessage : 'password should be 8-15 characters long. It should have atleast one uppercase,one lowercase,one digit and one special character.'");
				error.put("password", "password should be 8-15 characters long. It should have atleast one uppercase,one lowercase,one digit and one special character.");
				throw new PatternMismatchException("password should be 8-15 characters long. It should have atleast one uppercase,one lowercase,one digit and one special character.");
			}
		}
		//---------------------------failed Attempt------------------
		if(user.getFailedAttempt()<0 || user.getFailedAttempt()>3) {
			log.error("Validation{}: userLoginValidation{} : errorMessage: 'Failed attempts number cannot be less than 0 or greater than 3'");
			error.put("Failed Attempts","Failed attempts number cannot be less than 0 or greater than 3");
			throw new IllegalArgumentException("Failed attempts number cannot be less than 0 or greater than 3");
			
		}
		//------------------------------status--------------------------
		if(user.getStatus()==null) {
			log.error("Validation{}: userLoginValidation{}: errorMessage: 'Status parameter cannot be null/empty/blank'");
			error.put("Status", "Status parameter cannot be null/empty/blank");
			throw new IllegalArgumentException("Status parameter cannot be null/empty/blank");
			
		}else if(user.getStatus()!=AdminStatus.ACTIVE && user.getStatus()!=AdminStatus.BANNED){
			log.error("Validation{}: userLoginValidation{}: errorMessage: 'Invalid status. Allowed values are ACTIVE and BANNED'");
			error.put("status", "Invalid status. Allowed values are ACTIVE and BANNED");
			throw new IllegalStatusException("Invalid status. Allowed values are ACTIVE and BANNED");
		}
	}
}
