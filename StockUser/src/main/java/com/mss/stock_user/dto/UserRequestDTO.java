package com.mss.stock_user.dto;

import lombok.Data;

@Data
public class UserRequestDTO {
	private String firstName;
	private String lastName;
	private Long phoneNo;
	private String email;
	private String pancardNo;
	private String password;
	private String age;
	private String dob;
	private String address;
}
