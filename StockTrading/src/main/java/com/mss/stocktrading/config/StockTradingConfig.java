package com.mss.stocktrading.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StockTradingConfig {
	@Bean
	public ModelMapper beanCreation() {
		return new ModelMapper();
	}
}
