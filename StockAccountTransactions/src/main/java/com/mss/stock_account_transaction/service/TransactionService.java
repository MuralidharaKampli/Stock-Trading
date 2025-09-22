package com.mss.stock_account_transaction.service;

import java.time.LocalTime;
import java.util.List;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.mss.stock_account_transaction.dto.TransactionRequestDTO;
import com.mss.stock_account_transaction.entity.Transaction;
import com.mss.stock_account_transaction.entity.TransactionType;
import com.mss.stock_account_transaction.exception.TransactionStockAccountClientException;
import com.mss.stock_account_transaction.exception.TransactionStockClientException;
import com.mss.stock_account_transaction.exception.TransactionStockTradingClientException;
import com.mss.stock_account_transaction.feignclient.TransactionStockAccountClient;
import com.mss.stock_account_transaction.feignclient.TransactionStockClient;
import com.mss.stock_account_transaction.feignclient.TransactionStockTradingClient;
import com.mss.stock_account_transaction.repository.TransactionRepository;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repository;

    @Autowired
    private ModelMapper mapper;

    @Autowired
    private TransactionStockTradingClient tradingClient;

    @Autowired
    private TransactionStockClient stockClient;

    @Autowired
    private TransactionStockAccountClient accountClient;

    public ResponseEntity<Object> addTransaction(TransactionRequestDTO request) {
        LocalTime now = LocalTime.now();
        LocalTime startTime = LocalTime.of(9, 30);
        LocalTime endTime = LocalTime.of(15, 30);

        if (now.isBefore(startTime) || now.isAfter(endTime)) {
            return ResponseEntity.ok(Map.of("message", "You can't buy/ sell after trading hours"));
        }

        Transaction transaction = mapper.map(request, Transaction.class);
        TransactionType txnType = request.getTxnType();
        Double price;

        try {
            price = tradingClient.getPrice(request.getTickerSymbol());
        } catch (Exception e) {
            throw new TransactionStockTradingClientException("Stock trading service is not available, failed to get price");
        }

        if (price == null || price == 0.0) {
            transaction.setAmountPerQuantity(price);
            transaction.setTotalAmount(0.0);
            transaction.setStatus("Transaction Failed: Invalid price");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(repository.save(transaction));
        }

        Double totalAmount = request.getQuantity() * price;
        Double availableBalance;

        try {
            availableBalance = accountClient.getBalance(request.getPancardNo());
        } catch (Exception e) {
            throw new TransactionStockAccountClientException("Stock account service is not available, failed to get balance");
        }

        boolean isSell = txnType == TransactionType.SELL;
        boolean hasEnoughBalance = availableBalance != null && availableBalance >= totalAmount;

        transaction.setAmountPerQuantity(price);
        transaction.setTotalAmount(totalAmount);

        if (hasEnoughBalance || isSell) {
            transaction.setStatus("Transaction Success");
            Transaction savedTransaction = repository.save(transaction);

            try {
                stockClient.setVolume(savedTransaction.getTickerSymbol(), txnType.name(), savedTransaction.getQuantity());
            } catch (Exception e) {
            	repository.deleteById(savedTransaction.getTxnId());
                throw new TransactionStockClientException("Stock service is not available, failed to set volume");
            }

            double updatedBalance = isSell ? availableBalance + totalAmount : availableBalance - totalAmount;

            try {
                accountClient.updateBalance(request.getPancardNo(), updatedBalance);
            } catch (Exception e) {
            	repository.deleteById(savedTransaction.getTxnId());
                throw new TransactionStockAccountClientException("Stock account service is not available, failed to update balance");
            }

            return ResponseEntity.ok(savedTransaction);
        } else {
            transaction.setStatus("Transaction Failed: Insufficient balance");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(repository.save(transaction));
        }
    }
    
    @Scheduled(fixedDelay = 3000)
	public void schedulerOnEveryThreeSecond() {
		LocalTime now = LocalTime.now();
		LocalTime startTime = LocalTime.of(9, 30);
		LocalTime endTime = LocalTime.of(15, 30);

		if (now.isBefore(startTime) || now.isAfter(endTime)) {
			return;
		}

		List<Transaction> allTransaction = repository.findAll();
		for (Transaction transaction : allTransaction) {
			Double price = tradingClient.getPrice(transaction.getTickerSymbol());
			transaction.setAmountPerQuantity(price);
			Integer quantity = transaction.getQuantity();
			transaction.setTotalAmount(price * quantity);
			
			repository.save(transaction);
		}
	}
}
