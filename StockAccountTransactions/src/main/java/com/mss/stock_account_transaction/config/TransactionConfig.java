package com.mss.stock_account_transaction.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TransactionConfig {
	@Bean
	public ModelMapper beanCreation() {
		return new ModelMapper();
	}
}
