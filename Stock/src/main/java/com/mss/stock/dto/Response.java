package com.mss.stock.dto;

import lombok.Data;

@Data
public class Response {
	private String message;
	private String responseDate;
	private StockResponseDTO stock;
}
