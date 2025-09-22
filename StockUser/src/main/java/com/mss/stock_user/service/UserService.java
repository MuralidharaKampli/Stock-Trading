package com.mss.stock_user.service;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mss.stock_account.dto.AccountRequestDTO;
import com.mss.stock_user.dto.Response;
import com.mss.stock_user.dto.UserRequestDTO;
import com.mss.stock_user.dto.UserResponse;
import com.mss.stock_user.dto.UserResponseDTO;
import com.mss.stock_user.entity.User;
import com.mss.stock_user.exception.StockAccountClientException;
import com.mss.stock_user.feignClient.User_Account;
import com.mss.stock_user.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository repository;

	@Autowired
	private ModelMapper mapper;

	@Autowired
	private User_Account account;

	public ResponseEntity<Object> addUser(UserRequestDTO requestDTO) {
	    Optional<User> userFound = repository.findByPancardNo(requestDTO.getPancardNo());
	    UserResponse userResponse = new UserResponse();
	    Response response = new Response();

	    try {
	        if (userFound.isEmpty()) {
	            User mapUser = mapper.map(requestDTO, User.class);
	            User savedUser = repository.save(mapUser);
	            UserResponseDTO mapDto = mapper.map(savedUser, UserResponseDTO.class);
	            mapDto.setDematAccountNo(dematAccountGenerator(savedUser.getUserId()));

	            AccountRequestDTO accountDTO = new AccountRequestDTO();
	            accountDTO.setAccountNo(mapDto.getDematAccountNo());
	            accountDTO.setBalance(0.0);
	            accountDTO.setEmail(mapDto.getEmail());
	            accountDTO.setPancardNo(mapDto.getPancardNo());
	            accountDTO.setUserName(mapDto.getFirstName() + " " + mapDto.getLastName());

	            try {
	                int accountCreation = account.addAccount(accountDTO);
	                if (accountCreation == 0) {
	                    response.setMessage("User saved successfully, Demat account is opened");
	                } else {
	                    response.setMessage("User saved successfully, Demat account is not opened");
	                }
	            } catch (Exception e) {
	            	repository.deleteById(savedUser.getUserId());
	            	response.setUser(null);
	    	        response.setMessage("User save unsuccessful, Stock account service is not available");
	    	        response.setResponseDate(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
	    	        userResponse.setResponse(response);
	    	        return ResponseEntity.status(HttpStatus.CONFLICT).body(userResponse);
	            }

	            response.setUser(mapDto);
	            response.setResponseDate(
	                ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
	            userResponse.setResponse(response);
	            return ResponseEntity.status(HttpStatus.OK).body(userResponse);
	        } else {
	            response.setUser(null);
	            response.setMessage("User save unsuccessful, user with pancard number already exists");
	            response.setResponseDate(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
	            userResponse.setResponse(response);
	            return ResponseEntity.status(HttpStatus.CONFLICT).body(userResponse);
	        }
	    } catch (Exception e) {
	        response.setUser(null);
	        response.setMessage("User save unsuccessful, user phone number/email already exists");
	        response.setResponseDate(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
	        userResponse.setResponse(response);
	        return ResponseEntity.status(HttpStatus.CONFLICT).body(userResponse);
	    }
	}

	public ResponseEntity<Object> fetchUser(Long userId) {
		Optional<User> userFound = repository.findById(userId);
		UserResponse userResponse = new UserResponse();
		Response response = new Response();
		if (userFound.isPresent()) {
			User user = userFound.get();
			UserResponseDTO mapDto = mapper.map(user, UserResponseDTO.class);
			try {
				mapDto.setDematAccountNo(account.getAccountNo(user.getPancardNo()));
			} catch (Exception e) {
				throw new StockAccountClientException("Stock account service is not available, failed to get account number");
			}
			response.setUser(mapDto);
			response.setMessage("User fetch successful");
			response.setResponseDate(
					ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			userResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.OK).body(userResponse);
		} else {
			response.setUser(null);
			response.setMessage("User fetch unsuccessful, user not found");
			response.setResponseDate(
					ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			userResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(userResponse);
		}
	}

	public ResponseEntity<Object> deleteUser(Long userId) {
		Optional<User> userFound = repository.findById(userId);
		UserResponse userResponse = new UserResponse();
		Response response = new Response();
		if (userFound.isPresent()) {
			User user = userFound.get();
			UserResponseDTO mapDto = mapper.map(user, UserResponseDTO.class);
			try {
				mapDto.setDematAccountNo(account.getAccountNo(user.getPancardNo()));
			} catch (Exception e) {
				throw new StockAccountClientException("Stock account service is not available, failed to get account number");
			}
			try {
				account.deleteAccount(user.getPancardNo());
			} catch (Exception e) {
				throw new StockAccountClientException("Stock account service is not available, failed to delete account");
			}
			repository.deleteById(userId);
			response.setUser(mapDto);
			response.setMessage("User deleted successful");
			response.setResponseDate(
					ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			userResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.OK).body(userResponse);
		} else {
			response.setUser(null);
			response.setMessage("User delete unsuccessful, user not found");
			response.setResponseDate(
					ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			userResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(userResponse);
		}
	}

	public ResponseEntity<Object> updateUser(Long userId, UserRequestDTO requestDTO) {
		Optional<User> userFound = repository.findById(userId);
		UserResponse userResponse = new UserResponse();
		Response response = new Response();
		if (userFound.isPresent()) {
			User user = userFound.get();
			user.setFirstName(requestDTO.getFirstName());
			user.setLastName(requestDTO.getLastName());
			user.setPhoneNo(requestDTO.getPhoneNo());
			user.setEmail(requestDTO.getEmail());
			user.setPassword(requestDTO.getPassword());
			user.setAge(requestDTO.getAge());
			user.setDob(requestDTO.getDob());
			user.setAddress(requestDTO.getAddress());
			User savedUser = repository.save(user);
			
			AccountRequestDTO accountDTO = new AccountRequestDTO();
			accountDTO.setEmail(savedUser.getEmail());
			accountDTO.setUserName(savedUser.getFirstName() + " " + savedUser.getLastName());
			accountDTO.setPancardNo(savedUser.getPancardNo());
			try {
				account.updateAccount(accountDTO);
			} catch (Exception e) {
				throw new StockAccountClientException("Stock account service is not available, failed to update account");
			}
			
			UserResponseDTO mapDto = mapper.map(savedUser, UserResponseDTO.class);
			mapDto.setDematAccountNo(account.getAccountNo(user.getPancardNo()));
			response.setUser(mapDto);
			response.setMessage("User updated successful");
			response.setResponseDate(
					ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			userResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.OK).body(userResponse);
		} else {
			response.setUser(null);
			response.setMessage("User update unsuccessful, user not found");
			response.setResponseDate(
					ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			userResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.CONFLICT).body(userResponse);
		}
	}

	private String dematAccountGenerator(Long userId) {
		return String.valueOf(100000000 + userId);
	}
}
