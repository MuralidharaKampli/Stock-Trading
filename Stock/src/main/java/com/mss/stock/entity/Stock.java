package com.mss.stock.entity;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "M_ST_STOCK")
public class Stock {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stockId;
    private String tickerSymbol;         
    private String companyName;
    private String exchange;  
    private String createdDate = ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME);   
    private Double currentPrice;
    private Double openPrice;
    private Double closePrice;
    private Double dayHigh;
    private Double dayLow;
    private Long volume;                 
    private Double marketCap;            
    private Double peRatio;              
    private Double dividendYield;
    private String lastUpdated = ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME);   
}


