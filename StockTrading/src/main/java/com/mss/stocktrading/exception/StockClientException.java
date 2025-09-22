package com.mss.stocktrading.exception;

public class StockClientException extends RuntimeException{
	private static final long serialVersionUID = 1L;

	public StockClientException(String message) {
		super(message);
	}
}
