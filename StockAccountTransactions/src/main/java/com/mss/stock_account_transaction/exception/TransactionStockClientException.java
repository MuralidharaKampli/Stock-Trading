package com.mss.stock_account_transaction.exception;

public class TransactionStockClientException extends RuntimeException{
	private static final long serialVersionUID = 1L;

	public TransactionStockClientException(String message) {
		super(message);
	}
}
