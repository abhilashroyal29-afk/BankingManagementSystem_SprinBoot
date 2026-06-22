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

import com.example.demo.entity.Account;
import com.example.demo.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/accounts")
@Validated
public class AccountController {
	@Autowired
	private AccountService accountService;
	
	@PostMapping
	public Account createAccount(@Valid @RequestBody Account account) {
		return accountService.createAccount(account);
		
	}
	@GetMapping
	public List<Account> getAllAccounts(){
		return accountService.getAllAccounts();
		
		
	}
	@GetMapping("/{id}")
	public Account getAccountById(@PathVariable Long id) {
		return accountService.getAccountById(id);
		
	}

}
