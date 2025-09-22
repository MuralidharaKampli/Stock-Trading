package com.mss.stock_account_transaction.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mss.stock_account_transaction.dto.TransactionRequestDTO;
import com.mss.stock_account_transaction.service.TransactionService;

@RestController
@RequestMapping("/transaction")
public class TransactionController {
	@Autowired
	private TransactionService service;
	
	@PostMapping("/save")
	public ResponseEntity<Object> addTransaction(@RequestBody TransactionRequestDTO request){
		return service.addTransaction(request);
	}
}
