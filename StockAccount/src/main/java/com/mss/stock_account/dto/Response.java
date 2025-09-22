package com.mss.stock_account.dto;

import lombok.Data;

@Data
public class Response {
	private String message;
	private String responseDate;
	private AccountResponseDTO account;
}
