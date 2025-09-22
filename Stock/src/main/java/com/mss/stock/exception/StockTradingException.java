package com.mss.stock.exception;

public class StockTradingException extends RuntimeException{
	private static final long serialVersionUID = 1L;
	
	public StockTradingException(String message) {
        super(message);
    }
}
