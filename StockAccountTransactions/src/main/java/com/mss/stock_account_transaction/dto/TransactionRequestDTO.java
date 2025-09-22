package com.mss.stock_account_transaction.dto;

import com.mss.stock_account_transaction.entity.TransactionType;

import lombok.Data;

@Data
public class TransactionRequestDTO {
	private String accountNo;
	private String pancardNo;
	private TransactionType txnType;
	private String tickerSymbol;
	private Integer quantity;
}
