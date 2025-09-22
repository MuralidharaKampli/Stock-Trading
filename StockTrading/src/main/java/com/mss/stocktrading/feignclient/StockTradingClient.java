package com.mss.stocktrading.feignclient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.mss.stocktrading.entity.StockTrading;

@FeignClient(name = "Stock", url = "http://localhost:8081/stock")
public interface StockTradingClient {
	@PutMapping("/all")
	public void setAllStocks(@RequestBody List<StockTrading> stocks);
}
