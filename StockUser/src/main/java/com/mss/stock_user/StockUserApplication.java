package com.mss.stock_user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class StockUserApplication {

	public static void main(String[] args) {
		SpringApplication.run(StockUserApplication.class, args);
	}

}
