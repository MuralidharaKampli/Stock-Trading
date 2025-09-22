package com.mss.stock_user.dto;

import lombok.Data;

@Data
public class UserResponseDTO {
	private Long userId;
	private String firstName;
	private String lastName;
	private String dematAccountNo;
	private String createdAt;
	private Long phoneNo;
	private String email;
	private String pancardNo;
	private String password;
	private String age;
	private String dob;
	private String address;
}
