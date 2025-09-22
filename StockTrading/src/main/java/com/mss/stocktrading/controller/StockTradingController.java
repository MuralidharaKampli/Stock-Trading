package com.mss.stocktrading.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mss.stocktrading.dto.FinalPriceDto;
import com.mss.stocktrading.service.StockTradingService;

@RestController
@RequestMapping("/stocktrading")
public class StockTradingController {

	@Autowired
	private StockTradingService service;
	
	@PostMapping("/save")
	public void addStock(@RequestBody FinalPriceDto stock) {
		service.addStock(stock);
	}
	
	@GetMapping("/{tickerSymbol}")
	public Double getPrice(@PathVariable String tickerSymbol) {
		return service.getPrice(tickerSymbol);
	}
	
	@DeleteMapping("/delete/{tickerSymbol}")
	public void deleteStock(@PathVariable String tickerSymbol) {
		service.deleteStock(tickerSymbol);
	}
	
	@PutMapping("/update")
	public void updateStock(@RequestBody FinalPriceDto stock) {
		service.updateStock(stock);
	}
}

