package com.mss.stock_account.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mss.stock_account.dto.AccountRequestDTO;
import com.mss.stock_account.service.AccountService;

@RestController
@RequestMapping("/account")
public class AccountController {
	@Autowired
	private AccountService service;
	
	@PostMapping("/user-account")
	public int addAccount(@RequestBody AccountRequestDTO account) {
		return service.addAccount(account);
	}
	
	@GetMapping("/fetch/{accountId}")
	public ResponseEntity<Object> fetchAccount(@PathVariable Long accountId) {
		return service.fetchAccount(accountId);
	}
	
	@PutMapping("/update/{accountId}/{balance}")
	public ResponseEntity<Object> updateAccount(@PathVariable Long accountId, @PathVariable Double balance) {
		return service.updateAccountBalance(accountId, balance);
	}
	
	@GetMapping("/{pancardNo}")
    public String getAccountNo(@PathVariable String pancardNo) {
		return service.getAccountNo(pancardNo);
	}
	
	@DeleteMapping("/{pancardNo}")
    public void deleteAccount(@PathVariable String pancardNo) {
		service.deleteAccount(pancardNo);
	}
	
	@PutMapping("/update")
    public void updateAccount(@RequestBody AccountRequestDTO accountDTO) {
		service.updateAccount(accountDTO);
	}
	
	@GetMapping("/balance/{pancardNo}")
	public Double getBalance(@PathVariable String pancardNo) {
		return service.getBalance(pancardNo);
	}
	
	@PutMapping("/{pancardNo}/{balance}")
	public void updateBalance(@PathVariable String pancardNo, @PathVariable Double balance) {
		service.updateBalance(pancardNo, balance);
	}
}
