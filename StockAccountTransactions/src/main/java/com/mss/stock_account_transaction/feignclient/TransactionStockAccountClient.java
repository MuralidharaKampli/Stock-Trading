package com.mss.stock_account_transaction.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "StockAccount", url = "http://localhost:8083/account")
public interface TransactionStockAccountClient {
	@GetMapping("/balance/{pancardNo}")
	public Double getBalance(@PathVariable String pancardNo);
	
	@PutMapping("/{pancardNo}/{balance}")
	public void updateBalance(@PathVariable String pancardNo, @PathVariable Double balance);
}
