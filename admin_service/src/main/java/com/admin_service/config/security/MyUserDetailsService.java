package com.admin_service.config.security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.admin_service.entity.AdminLogin;
import com.admin_service.repository.AdminLoginRepository;


@Service
public class MyUserDetailsService implements UserDetailsService{

	private AdminLoginRepository userRepository;

	@Autowired
	public MyUserDetailsService(AdminLoginRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		AdminLogin user = userRepository.findByEmail(username)
		        .orElseThrow(() ->
		            new UsernameNotFoundException(
		                "User not found with username: " + username
		            )
		        );
		return new MyUserDetails(user);
	}
	
	
}
