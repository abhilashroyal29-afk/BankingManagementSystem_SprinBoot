package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.DepositRequest;
import com.example.demo.dto.TransferRequest;
import com.example.demo.dto.WithdrawRequest;
import com.example.demo.entity.Transaction;
import com.example.demo.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/transactions")
@Validated
public class TransactionController {
	@Autowired
	private TransactionService transactionService;
	
	@PostMapping("/deposit")
	public String deposit(@Valid @RequestBody DepositRequest request) {
		return transactionService.deposit(request.getAccountId(),request.getAmount());
		
	}
	@PostMapping("/withdraw")
	public String withdraw(@Valid @RequestBody WithdrawRequest request) {
		return transactionService.withdraw(request.getAccountId(),request.getAmount());
	}
	@PostMapping("/transfer")
	public String transfer(@Valid @RequestBody TransferRequest request) {
		return transactionService.transfer(request.getFromAccountId(),request.getToAccountId(),request.getAmount());
	}
	@GetMapping("/history/{accountId}")
	public List<Transaction> getTransactionHistory(
	        @PathVariable Long accountId) {

	    return transactionService
	            .getTransactionHistory(accountId);
	}
	

}
