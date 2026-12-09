package com.user_service.repository;

import org.springframework.stereotype.Repository;

import com.user_service.entity.User;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


@Repository
public interface CustomerRepository extends JpaRepository<User,Long>{

	Optional<User> findByEmail(String email);
	List<User> findByBanStatus(boolean banStatus);
	long countByBanStatus(boolean banStatus);
}
