package com.mss.stock_account.service;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.mss.stock_account.dto.AccountRequestDTO;
import com.mss.stock_account.dto.AccountResponse;
import com.mss.stock_account.dto.AccountResponseDTO;
import com.mss.stock_account.dto.Response;
import com.mss.stock_account.entity.Account;
import com.mss.stock_account.repository.AccountRepository;

@Service
public class AccountService {
	@Autowired
	private AccountRepository repository;
	
	@Autowired
	private ModelMapper mapper;
	
	public int addAccount(@RequestBody AccountRequestDTO account) {
		Account savedAccount = repository.save(mapper.map(account, Account.class));
		if(savedAccount == null) {
			return 1;
		}else {
			return 0;
		}
	}
	
	public ResponseEntity<Object> fetchAccount(Long accountId) {
		Optional<Account> accountFound = repository.findById(accountId);
		AccountResponse accountResponse = new AccountResponse();
		Response response = new Response();
		if(accountFound.isPresent()) {
			AccountResponseDTO accountDTO = mapper.map(accountFound.get(), AccountResponseDTO.class);
			response.setMessage("Account fetched successful");
			response.setResponseDate(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			response.setAccount(accountDTO);
			accountResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.OK).body(accountResponse);
		}else {
			response.setMessage("Account fetch unsuccessful, account not found");
			response.setResponseDate(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			response.setAccount(null);
			accountResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.CONFLICT).body(accountResponse); 
		}
	}
	
	public void deleteAccount(String pancardNo) {
		Optional<Account> accountFound = repository.findByPancardNo(pancardNo);
		if(accountFound.isPresent()) {
			repository.deleteById(accountFound.get().getAccountId());
		}
	}
	
	public ResponseEntity<Object> updateAccountBalance(Long accountId, Double balance) {
		Optional<Account> accountFound = repository.findById(accountId);
		AccountResponse accountResponse = new AccountResponse();
		Response response = new Response();
		if(accountFound.isPresent()) {
			Account account = accountFound.get();
			account.setBalance(balance);
			Account savedAccount = repository.save(account);
			AccountResponseDTO mapAccount = mapper.map(savedAccount, AccountResponseDTO.class);
			response.setMessage("Account balance updated successful");
			response.setResponseDate(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			response.setAccount(mapAccount);
			accountResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.OK).body(accountResponse);
		}else {
			response.setMessage("Account balance update unsuccessful, account not found");
			response.setResponseDate(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")).format(DateTimeFormatter.ISO_DATE_TIME));
			response.setAccount(null);
			accountResponse.setResponse(response);
			return ResponseEntity.status(HttpStatus.CONFLICT).body(accountResponse); 
		}
	}

	public String getAccountNo(String pancardNo) {
		Optional<Account> accountFound = repository.findByPancardNo(pancardNo);
		if(accountFound.isEmpty()) {
			return "No demat account active";
		}
		return accountFound.get().getAccountNo();
	}

	public void updateAccount(AccountRequestDTO accountDTO) {
		Optional<Account> accountFound = repository.findByPancardNo(accountDTO.getPancardNo());
		if(accountFound.isPresent()) {
			Account account = accountFound.get();
			account.setUserName(accountDTO.getUserName());
			account.setEmail(accountDTO.getEmail());
			repository.save(account);
		}
	}

	public Double getBalance(String pancardNo) {
		Optional<Account> accountFound = repository.findByPancardNo(pancardNo);
		return accountFound.get().getBalance();
	}

	public void updateBalance(String pancardNo, Double balance) {
		Optional<Account> accountFound = repository.findByPancardNo(pancardNo);
		if(accountFound.isPresent()) {
			Account account = accountFound.get();
			account.setBalance(balance);
			repository.save(account);
		}
	}
}
