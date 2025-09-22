package com.mss.stock.dto;

import lombok.Data;

@Data
public class StockResponseDTO {
	private Long stockId;
	private String tickerSymbol;         
    private String companyName;
    private String exchange;  
    private Double currentPrice;
    private Long volume;                 
    private Double marketCap;            
    private Double peRatio;              
    private Double dividendYield;
    private String lastUpdated;
}
