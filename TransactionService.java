package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Transaction;

public interface TransactionService {
	
	String deposit(Long accountId,double amount);
	String withdraw(Long accountId,double amount);
	
	String transfer(Long fromAccountId,Long toAccountId,double amount);
	
	List<Transaction> getTransactionHistory(Long accountId);
	
	

}
