package com.mss.stock_user.dto;

import lombok.Data;

@Data
public class Response {
	private String message;
	private String responseDate;
	private UserResponseDTO user;
}
