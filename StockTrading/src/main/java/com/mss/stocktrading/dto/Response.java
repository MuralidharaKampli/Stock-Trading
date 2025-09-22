package com.mss.stocktrading.dto;

import java.util.List;

import lombok.Data;

@Data
public class Response {
	private String message;
	private String responseDate;
	private List<FinalPriceDto> stocks;
}
