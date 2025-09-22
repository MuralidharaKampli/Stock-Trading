package com.mss.stock_user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mss.stock_user.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
	public Optional<User> findByPancardNo(String panNo);
}
