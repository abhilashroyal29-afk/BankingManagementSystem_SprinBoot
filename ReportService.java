package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Transaction;

public interface ReportService {
	
	List<Transaction>getAccountStatement(Long accountId);
	
	double getAccountBalance(Long accountId);

}
