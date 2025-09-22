package com.mss.stock_user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mss.stock_user.dto.UserRequest;
import com.mss.stock_user.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	private UserService service;
	
	@PostMapping("/save")
	public ResponseEntity<Object> addUser(@RequestBody UserRequest userRequest){
		return service.addUser(userRequest.getRequest().getUser());
	}
	
	@GetMapping("/fetch/{userId}")
	private ResponseEntity<Object> fetchUser(@PathVariable Long userId){
		return service.fetchUser(userId);
	}
	
	@DeleteMapping("/delete/{userId}")
	public ResponseEntity<Object> deleteUser(@PathVariable Long userId){
		return service.deleteUser(userId);
	}
	
	@PutMapping("/update/{userId}")
	public ResponseEntity<Object> updateUser(@PathVariable Long userId, @RequestBody UserRequest userRequest){
		return service.updateUser(userId, userRequest.getRequest().getUser());
	}
}
