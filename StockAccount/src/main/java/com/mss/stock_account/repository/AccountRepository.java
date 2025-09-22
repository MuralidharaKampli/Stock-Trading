package com.mss.stock_account.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mss.stock_account.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long>{
	public Optional<Account> findByPancardNo(String pancardNo);
}
