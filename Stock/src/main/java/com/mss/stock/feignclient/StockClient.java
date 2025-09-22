package com.mss.stock.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.mss.stocktrading.dto.FinalPriceDto;

@FeignClient(name = "StockTrading", url = "http://localhost:8084/stocktrading")
public interface StockClient {
	@PostMapping("/save")
	public void addStock(@RequestBody FinalPriceDto stock);
	
	@DeleteMapping("/delete/{tickerSymbol}")
	public void deleteStock(@PathVariable String tickerSymbol);
	
	@PutMapping("/update")
	public void updateStock(@RequestBody FinalPriceDto stock);
}
