package com.mss.stock.dto;

import lombok.Data;

@Data
public class StockRequestDTO {
    private String tickerSymbol;         
    private String companyName;
    private String exchange;  
    private Double currentPrice;
    private Double openPrice;
    private Double closePrice;
    private Double dayHigh;
    private Double dayLow;
    private Long volume;                 
    private Double marketCap;            
    private Double peRatio;              
    private Double dividendYield;
}
