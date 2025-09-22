package com.mss.stock_account.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AccountConfig {
	@Bean
	public ModelMapper beanCreation() {
		return new ModelMapper();
	}
}
