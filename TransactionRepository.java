package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Account;
import com.example.demo.entity.Transaction;
import java.util.List;


public interface TransactionRepository extends JpaRepository<Transaction, Long> 
{
	List<Transaction> findByAccountAccountId(Long accountId);



}
