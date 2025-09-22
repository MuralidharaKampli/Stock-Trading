package com.mss.stock_user.feignClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.mss.stock_account.dto.AccountRequestDTO;

@FeignClient(name = "StockAccount", url = "http://localhost:8083/account") 
public interface User_Account {
	@PostMapping("/user-account")
    public int addAccount(@RequestBody AccountRequestDTO account);
	
	@GetMapping("/{pancardNo}")
    public String getAccountNo(@PathVariable String pancardNo);
	
	@DeleteMapping("/{pancardNo}")
    public void deleteAccount(@PathVariable String pancardNo);
	
	@PutMapping("/update")
    public void updateAccount(@RequestBody AccountRequestDTO accountDTO);
}
