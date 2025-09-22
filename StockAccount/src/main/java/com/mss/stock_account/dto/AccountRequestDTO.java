package com.mss.stock_account.dto;

import lombok.Data;

@Data
public class AccountRequestDTO {
	private String accountNo;
	private String userName;
	private String email;
	private String pancardNo;
	private Double balance; 
}
