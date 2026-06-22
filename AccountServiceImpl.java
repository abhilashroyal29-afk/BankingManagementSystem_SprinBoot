package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Account;
import com.example.demo.entity.Customer;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.service.AccountService;

@Service
public class AccountServiceImpl  implements AccountService{
	@Autowired
	private AccountRepository accountRepository;
	@Autowired
	private CustomerRepository customerRepository;

	@Override
	public Account createAccount(Account account) {
		Long customerId = account.getCustomer().getCustomerId();
		
		Customer customer = customerRepository.findById(customerId).orElseThrow(() ->
		                          new ResourceNotFoundException("Customers Not Found"));
		account.setCustomer(customer);
		
		
		return accountRepository.saveAndFlush(account);
	}

	@Override
	public List<Account> getAllAccounts() {
		
		return accountRepository.findAll();
	}

	@Override
	public Account getAccountById(Long accountId) {
		
		return accountRepository.findById(accountId).orElseThrow(() ->
        new ResourceNotFoundException("Customers Not Found"));
	}

}
