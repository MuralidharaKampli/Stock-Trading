package com.mss.stocktrading.service;

import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.mss.stocktrading.dto.FinalPriceDto;
import com.mss.stocktrading.entity.StockTrading;
import com.mss.stocktrading.exception.StockClientException;
import com.mss.stocktrading.feignclient.StockTradingClient;
import com.mss.stocktrading.repository.StockTradingRepository;

@Service
public class StockTradingService {
	@Autowired
	private StockTradingRepository repository;

	@Autowired
	private StockTradingClient client;

	@Scheduled(fixedDelay = 3000)
	public void schedulerOnEveryThreeSecond() {
		LocalTime now = LocalTime.now();
		LocalTime startTime = LocalTime.of(9, 30);
		LocalTime endTime = LocalTime.of(15, 30);

		if (now.isBefore(startTime) || now.isAfter(endTime)) {
			return;
		}

		List<StockTrading> stocks = repository.findAll();
		for (StockTrading stock : stocks) {
			double currentPrice = stock.getCurrentPrice();
			double change = (new Random().nextDouble() * 2 - 1) * 10;
			currentPrice += change;
			if(currentPrice < 0) {
				currentPrice = 0;
			}

			stock.setDayHigh(Math.max(stock.getDayHigh(), currentPrice));
			stock.setDayLow(Math.min(stock.getDayLow(), currentPrice));
			stock.setCurrentPrice(currentPrice);
			stock.setUpdatedTime(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));

			repository.save(stock);
		}
	}

	@Scheduled(cron = "0 30 15 * * MON-FRI")
	public void storeFinalStockValues() {
		List<StockTrading> stocks = repository.findAll();
		try {
			client.setAllStocks(stocks);
		} catch (Exception e) {
			throw new StockClientException("Stock service is not available, failed to set all stocks");
		}
	}

	public void addStock(FinalPriceDto stock) {
		Optional<StockTrading> stockFound = repository.findByTickerSymbol(stock.getTickerSymbol());
		if (stockFound.isPresent()) {
			StockTrading stockTrading = stockFound.get();
			stockTrading.setOpenPrice(stock.getOpenPrice());
			stockTrading.setClosePrice(stock.getClosePrice());
			stockTrading.setCurrentPrice(stock.getClosePrice());
			stockTrading.setDayHigh(stock.getDayHigh());
			stockTrading.setDayLow(stock.getDayLow());
			stockTrading.setUpdatedTime(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			repository.save(stockTrading);
		}else {
			StockTrading stockTrading = new StockTrading();
			stockTrading.setTickerSymbol(stock.getTickerSymbol());
			stockTrading.setOpenPrice(stock.getOpenPrice());
			stockTrading.setClosePrice(stock.getClosePrice());
			stockTrading.setCurrentPrice(stock.getClosePrice());
			stockTrading.setDayHigh(stock.getDayHigh());
			stockTrading.setDayLow(stock.getDayLow());
			stockTrading.setUpdatedTime(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			repository.save(stockTrading);
		}
	}

	public Double getPrice(String tickerSymbol) {
		Optional<StockTrading> stockFound = repository.findByTickerSymbol(tickerSymbol);
		if(stockFound.isPresent()) {
			return stockFound.get().getCurrentPrice();
		}
		return 0.0;
	}

	public void deleteStock(String tickerSymbol) {
		Optional<StockTrading> stockFound = repository.findByTickerSymbol(tickerSymbol);
		if(stockFound.isPresent()) {
			repository.deleteById(stockFound.get().getId());
		}
	}

	public void updateStock(FinalPriceDto stock) {
		Optional<StockTrading> stockFound = repository.findByTickerSymbol(stock.getTickerSymbol());
		if (stockFound.isPresent()) {
			StockTrading stockTrading = stockFound.get();
			stockTrading.setOpenPrice(stock.getOpenPrice());
			stockTrading.setClosePrice(stock.getClosePrice());
			stockTrading.setCurrentPrice(stock.getClosePrice());
			stockTrading.setDayHigh(stock.getDayHigh());
			stockTrading.setDayLow(stock.getDayLow());
			stockTrading.setUpdatedTime(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			repository.save(stockTrading);
		}else {
			StockTrading stockTrading = new StockTrading();
			stockTrading.setTickerSymbol(stock.getTickerSymbol());
			stockTrading.setOpenPrice(stock.getOpenPrice());
			stockTrading.setClosePrice(stock.getClosePrice());
			stockTrading.setCurrentPrice(stock.getClosePrice());
			stockTrading.setDayHigh(stock.getDayHigh());
			stockTrading.setDayLow(stock.getDayLow());
			stockTrading.setUpdatedTime(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			repository.save(stockTrading);
		}
	}
}
