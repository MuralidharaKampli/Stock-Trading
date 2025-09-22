package com.mss.stocktrading.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mss.stocktrading.entity.StockTrading;

public interface StockTradingRepository extends JpaRepository<StockTrading, Long>{

	public Optional<StockTrading> findByTickerSymbol(String tickerSymbol);

}
