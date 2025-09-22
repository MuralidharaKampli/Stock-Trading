package com.mss.stock_account_transaction.entity;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "M_ST_STOCK_ACCOUNT_TRANSACTION")
public class Transaction {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long txnId;
	private String accountNo;
	private String pancardNo;
	@Enumerated(EnumType.STRING)
	private TransactionType txnType;
	private String tickerSymbol;
	private Integer quantity;
	private Double amountPerQuantity;
	private Double totalAmount;
	private String txnDate = ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME);
	private String status;
}
