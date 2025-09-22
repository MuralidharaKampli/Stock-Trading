package com.mss.stock_account_transaction.dto;

import com.mss.stock_account_transaction.entity.TransactionType;

import lombok.Data;

@Data
public class TransactionResponseDTO {
	private Long txnId;
	private String accountNo;
	private String pancardNo;
	private TransactionType txnType;
	private String tickerSymbol;
	private Integer quantity;
	private Double amountPerQuantity;
	private Double totalAmount;
	private String txnDate;
	private String status;
}
