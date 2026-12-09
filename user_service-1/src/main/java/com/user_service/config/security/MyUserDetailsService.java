package com.user_service.config.security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.user_service.entity.User;
import com.user_service.repository.UserRepository;

@Service
public class MyUserDetailsService implements UserDetailsService{

	private UserRepository userRepository;

	@Autowired
	public MyUserDetailsService(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		User user = userRepository.findByEmail(username)
		        .orElseThrow(() ->
		            new UsernameNotFoundException(
		                "User not found with username: " + username
		            )
		        );
		return new MyUserDetails(user);
	}
	
	
}
