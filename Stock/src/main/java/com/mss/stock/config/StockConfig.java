package com.mss.stock.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StockConfig {
	@Bean
	public ModelMapper beanCreation() {
		return new ModelMapper();
	}
}
