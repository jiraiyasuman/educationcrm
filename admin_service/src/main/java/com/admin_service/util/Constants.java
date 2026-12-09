package com.admin_service.util;

public class Constants {

	public static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\\\.[a-zA-Z]{2,6}$";
	public static final String MONO_REGEX = "^[7-9][0-9][9]$";
	public static final String DEFAULT_PAGE_NO_STRING="0";
	public static final String DEFAULT_PAGE_SIZE = "10";
	public static final String PASSWORD_REGEX = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[^a-zA-Z0-9\\\\s])\\\\S{8,15}$";
}
