package com.mss.stock.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mss.stock.entity.Stock;

public interface StockRepository extends JpaRepository<Stock, Long>{
	
	Optional<Stock> findByTickerSymbol(String tickerSymbol);

}
