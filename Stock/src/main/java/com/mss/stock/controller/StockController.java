package com.mss.stock.controller;

import java.util.List;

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

import com.mss.stock.dto.StockRequest;
import com.mss.stock.service.StockService;
import com.mss.stocktrading.dto.FinalPriceDto;
import com.mss.stocktrading.entity.StockTrading;

@RestController
@RequestMapping("/stock")
public class StockController {
	@Autowired
	private StockService service;

	@PostMapping("/save")
	public ResponseEntity<Object> addStock(@RequestBody StockRequest stockRequest) {
		return service.addStock(stockRequest.getRequest());
	}

	@DeleteMapping("/delete/{stockId}")
	public ResponseEntity<Object> deleteStock(@PathVariable Long stockId) {
		return service.deleteStock(stockId);
	}

	@GetMapping("/fetch/{stockId}")
	public ResponseEntity<Object> fetchStock(@PathVariable Long stockId) {
		return service.fetchStock(stockId);
	}

	@PutMapping("/update/{stockId}")
	public ResponseEntity<Object> updateStock(@PathVariable Long stockId, @RequestBody StockRequest stockRequest) {
		return service.updateStock(stockId, stockRequest.getRequest());
	}
	
	@GetMapping("/all")
    public List<FinalPriceDto> getAllStocks(){
		return service.getAllStocks();
	}
	
	@PutMapping("/all")
	public void setAllStocks(@RequestBody List<StockTrading> stocks){
		service.setAllStocks(stocks);
	}
	
	@PutMapping("/{tickerSymbol}/{txnType}/{quantity}")
	public void setVolume(@PathVariable String tickerSymbol, @PathVariable String txnType, @PathVariable Integer quantity) {
		service.setVolume(tickerSymbol,txnType,quantity);
	}
}
