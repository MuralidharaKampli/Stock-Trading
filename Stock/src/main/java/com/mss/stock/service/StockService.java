package com.mss.stock.service;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mss.stock.dto.Request;
import com.mss.stock.dto.Response;
import com.mss.stock.dto.StockResponse;
import com.mss.stock.dto.StockResponseDTO;
import com.mss.stock.entity.Stock;
import com.mss.stock.exception.StockTradingException;
import com.mss.stock.feignclient.StockClient;
import com.mss.stock.repository.StockRepository;
import com.mss.stocktrading.dto.FinalPriceDto;
import com.mss.stocktrading.entity.StockTrading;

@Service
public class StockService {
	@Autowired
	private StockRepository repository;
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private StockClient client;
	
	public ResponseEntity<Object> addStock(Request request){
		Optional<Stock> stockFound = repository.findByTickerSymbol(request.getStock().getTickerSymbol());
		StockResponse stockResponse = new StockResponse();
		Response response = new Response();
		if(stockFound.isEmpty()) {
			Stock stock = mapper.map(request.getStock(), Stock.class);
			
			Stock savedStock = repository.save(stock);
			
			FinalPriceDto finalPriceDto = new FinalPriceDto();
			finalPriceDto.setTickerSymbol(savedStock.getTickerSymbol());
			finalPriceDto.setOpenPrice(savedStock.getOpenPrice());
			finalPriceDto.setClosePrice(savedStock.getClosePrice());
			finalPriceDto.setDayHigh(savedStock.getDayHigh());
			finalPriceDto.setDayLow(savedStock.getDayLow());
			try{
				client.addStock(finalPriceDto);
			}catch(Exception e){
				repository.deleteById(savedStock.getStockId());
				throw new StockTradingException("Market is closed");
			}
			
			StockResponseDTO stockResponseDTO = mapper.map(stock, StockResponseDTO.class);
			response.setStock(stockResponseDTO);
			response.setMessage("Stock added successful");
			response.setResponseDate(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			stockResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.OK).body(stockResponse);
		}else {
			response.setStock(null);
			response.setMessage("Stock add unsuccessful, stock already exists");
			response.setResponseDate(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			stockResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.CONFLICT).body(stockResponse);
		}
	}
	
	public ResponseEntity<Object> deleteStock(Long stockId){
		Optional<Stock> stockFound = repository.findById(stockId);
		StockResponse stockResponse = new StockResponse();
		Response response = new Response();
		if(stockFound.isPresent()) {
			StockResponseDTO stockResponseDTO = mapper.map(stockFound.get(), StockResponseDTO.class);
			client.deleteStock(stockResponseDTO.getTickerSymbol());
			repository.deleteById(stockId);
			response.setStock(stockResponseDTO);
			response.setMessage("Stock deleted successful");
			response.setResponseDate(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			stockResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.OK).body(stockResponse);
		}else {
			response.setStock(null);
			response.setMessage("Stock delete unsuccessful, stock not found");
			response.setResponseDate(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			stockResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(stockResponse);
		}
	}
	
	public ResponseEntity<Object> fetchStock(Long stockId){
		Optional<Stock> stockFound = repository.findById(stockId);
		StockResponse stockResponse = new StockResponse();
		Response response = new Response();
		if(stockFound.isPresent()) {
			StockResponseDTO stockResponseDTO = mapper.map(stockFound.get(), StockResponseDTO.class);
			response.setStock(stockResponseDTO);
			response.setMessage("Stock fetch successful");
			response.setResponseDate(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			stockResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.OK).body(stockResponse);
		}else {
			response.setStock(null);
			response.setMessage("Stock fetch unsuccessful, stock not found");
			response.setResponseDate(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			stockResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(stockResponse);
		}
	}
	
	public ResponseEntity<Object> updateStock(Long stockId, Request request){
		Optional<Stock> stockFound = repository.findById(stockId);
		StockResponse stockResponse = new StockResponse();
		Response response = new Response();
		if(stockFound.isPresent()) {
			Stock stock = stockFound.get();
			stock.setCompanyName(request.getStock().getCompanyName());
			stock.setExchange(request.getStock().getExchange());
			stock.setCurrentPrice(request.getStock().getCurrentPrice());
			stock.setOpenPrice(request.getStock().getOpenPrice());
			stock.setClosePrice(request.getStock().getClosePrice());
			stock.setDayHigh(request.getStock().getDayHigh());
			stock.setDayLow(request.getStock().getDayLow());
			stock.setVolume(request.getStock().getVolume());
			stock.setMarketCap(request.getStock().getMarketCap());
			stock.setPeRatio(request.getStock().getPeRatio());
			stock.setDividendYield(request.getStock().getDividendYield());
			stock.setLastUpdated(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			Stock savedStock = repository.save(stock);
			
			FinalPriceDto finalPriceDto = new FinalPriceDto();
			finalPriceDto.setTickerSymbol(savedStock.getTickerSymbol());
			finalPriceDto.setOpenPrice(savedStock.getOpenPrice());
			finalPriceDto.setClosePrice(savedStock.getClosePrice());
			finalPriceDto.setDayHigh(savedStock.getDayHigh());
			finalPriceDto.setDayLow(savedStock.getDayLow());
			client.updateStock(finalPriceDto);
			
			StockResponseDTO stockResponseDTO = mapper.map(stock, StockResponseDTO.class);
			response.setStock(stockResponseDTO);
			response.setMessage("Stock updated successful");
			response.setResponseDate(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			stockResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.OK).body(stockResponse);
		}else {
			response.setStock(null);
			response.setMessage("Stock update unsuccessful, stock not found");
			response.setResponseDate(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			stockResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(stockResponse);
		}
	}

	public List<FinalPriceDto> getAllStocks() {
		List<Stock> Stocks = repository.findAll(); 
		List<FinalPriceDto> finalPriceDtos = new ArrayList<FinalPriceDto>();
		for(Stock s : Stocks) {
			FinalPriceDto finalPriceDto = new FinalPriceDto();
			finalPriceDto.setTickerSymbol(s.getTickerSymbol());
			finalPriceDto.setOpenPrice(s.getOpenPrice());
			finalPriceDto.setClosePrice(s.getClosePrice());
			finalPriceDto.setDayHigh(s.getDayHigh());
			finalPriceDto.setDayLow(s.getDayLow());
			finalPriceDtos.add(finalPriceDto);
		}
		return finalPriceDtos;
	}

	public void setAllStocks(List<StockTrading> stocks) {
		for(StockTrading stock : stocks) {
			Optional<Stock> stockFound = repository.findByTickerSymbol(stock.getTickerSymbol());
			if(stockFound.isPresent()) {
				Stock stock2 = stockFound.get();
				stock2.setOpenPrice(stock.getOpenPrice());
				stock2.setClosePrice(stock.getCurrentPrice());
				stock2.setCurrentPrice(stock.getCurrentPrice());
				stock2.setDayHigh(stock.getDayHigh());
				stock2.setDayLow(stock.getDayLow());
				stock2.setLastUpdated(stock.getUpdatedTime());
				repository.save(stock2);
			}
		}
	}

	public void setVolume(String tickerSymbol, String txnType, Integer quantity) {
		Optional<Stock> stockFound = repository.findByTickerSymbol(tickerSymbol);
		if(stockFound.isPresent()) {
			Stock stock = stockFound.get();
			Long volume = stock.getVolume();
			if(txnType.equalsIgnoreCase("BUY")) {
				stock.setVolume(volume - quantity);
			}else {
				stock.setVolume(volume + quantity);
			}
			repository.save(stock);
		}
	}
}
