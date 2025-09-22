package com.mss.stock_account.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "M_ST_STOCK_ACCOUNT")
public class Account {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long accountId;
	@Column(unique = true)
	private String accountNo;
	private String userName;
	@Column(unique = true)
	private String email;
	@Column(unique = true)
	private String pancardNo;
	private Double balance;
}
