package com.mss.stocktrading.dto;

import lombok.Data;

@Data
public class FinalPriceDto {
    private String tickerSymbol;
    private Double openPrice;
    private Double closePrice;
    private Double dayHigh;
    private Double dayLow;
}
