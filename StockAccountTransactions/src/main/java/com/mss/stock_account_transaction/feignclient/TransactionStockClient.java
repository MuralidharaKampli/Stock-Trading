package com.mss.stock_account_transaction.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "Stock", url = "http://localhost:8081/stock")
public interface TransactionStockClient {
	@PutMapping("/{tickerSymbol}/{txnType}/{quantity}")
	public void setVolume(@PathVariable String tickerSymbol, @PathVariable String txnType, @PathVariable Integer quantity);
}
