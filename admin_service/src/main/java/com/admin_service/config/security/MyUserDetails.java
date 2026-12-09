package com.admin_service.config.security;

import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import com.admin_service.entity.AdminLogin;
public class MyUserDetails implements UserDetails{

	private AdminLogin user;
	public MyUserDetails(AdminLogin user) {
		// TODO Auto-generated constructor stub
		this.user=user;
	}
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_USER");
		return Arrays.asList(authority);
	}
	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return user.getPassword();
	}
	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return user.getEmail();
	}
	public AdminLogin getUser() {
		return user;
	}
	public void setUser(AdminLogin user) {
		this.user=user;
	}
 @Override public boolean isEnabled(){
	 return user.isEnable();
	 }
 @Override public boolean isAccountNonLocked(){
	 return user.isAccountNonLocked();
	 }
 @Override public boolean isAccountNonExpired(){
	 return true;
	 }
 @Override public boolean isCredentialsNonExpired(){
	 return true;
	 }
}
