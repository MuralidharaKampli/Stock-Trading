package com.mss.stock_account_transaction.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "StockTrading", url = "http://localhost:8084/stocktrading")
public interface TransactionStockTradingClient {
	@GetMapping("/{tickerSymbol}")
	public Double getPrice(@PathVariable String tickerSymbol);
}
