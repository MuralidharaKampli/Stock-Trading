package com.mss.stock_user.exception;

public class StockAccountClientException extends RuntimeException{
	private static final long serialVersionUID = 1L;

	public StockAccountClientException(String message) {
		super(message);
	}
}
