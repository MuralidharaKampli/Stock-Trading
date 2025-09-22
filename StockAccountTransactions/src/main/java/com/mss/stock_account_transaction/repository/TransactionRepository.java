package com.mss.stock_account_transaction.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mss.stock_account_transaction.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long>{

}
