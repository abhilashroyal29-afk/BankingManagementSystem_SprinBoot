package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Account;
import com.example.demo.entity.Transaction;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.AccountRepository;
import com.example.demo.service.ReportService;

@Service
public class ReportServiceImpl
        implements ReportService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public double getAccountBalance(
            Long accountId) {

        Account account =
                accountRepository.findById(accountId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account Not Found"));

        return account.getBalance();
    }

	@Override
	public List<Transaction> getAccountStatement(Long accountId) {
		
		return null;
	}
}
