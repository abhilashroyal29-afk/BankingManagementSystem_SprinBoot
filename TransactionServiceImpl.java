package com.example.demo.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Account;
import com.example.demo.entity.Transaction;
import com.example.demo.exception.InsufficientBalanceException;
import com.example.demo.exception.InvalidTransactionException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.TransactionRepository;
import com.example.demo.service.TransactionService;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@Slf4j
public class TransactionServiceImpl
        implements TransactionService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

	@Override
	public String deposit(Long accountId, double amount) {
		log.info("Deposit startd for accountId : {}",accountId);
		if(amount<=0) {
			throw new InvalidTransactionException("Amount Must be greater than Zero");
		}
		Account account = accountRepository.findById(accountId).orElseThrow(()->
		                    new ResourceNotFoundException(" Account Not Found"));
		account.setBalance(account.getBalance());
		accountRepository.save(account);
		saveTransaction(account,"deposit",amount);
		log.info("Deposit Sucessfull.Anount: {}",amount);
		return "Amount Deposited Sucessfully";
	}

	@Override
	public String withdraw(Long accountId, double amount) {
		log.info("Withdraw startd for accountId : {}",accountId);

		if(amount<=0) {
			throw new InvalidTransactionException("Amount Must be greater than Zero");
		}
		Account account = accountRepository.findById(accountId).orElseThrow(()->
		                    new ResourceNotFoundException(" Account Not Found"));
		
		if(account.getBalance()<amount) {
			throw new InsufficientBalanceException("Insufficient Balance");
		}
		account.setBalance(account.getBalance()-amount);
		accountRepository.save(account);
		saveTransaction(account,"Withdraw",amount);
		log.info("Withdraw sucessfull.: {}",amount);
		return " Amount Withdrawn Sucessfully";
	}

	@Override
	public String transfer(Long fromAccountId, Long toAccountId, double amount) {
		log.info("Transfer started from {} to {}",fromAccountId,toAccountId);
		if(amount<=0) {
			throw new InvalidTransactionException("Amount Must be greater than Zero");
		}
		
		if(fromAccountId.equals(toAccountId)) {
			throw new InvalidTransactionException("Can't Transfer to same account");
		}
		Account sender = accountRepository.findById(fromAccountId).orElseThrow(() ->
		                         new ResourceNotFoundException("Sender Account Not Found"));
		
		Account reciever = accountRepository.findById(toAccountId).orElseThrow(() ->
        new ResourceNotFoundException("Reciever Account Not Found"));
		if(sender.getBalance()<amount) {
			throw new InsufficientBalanceException("Insufficient Balance");
			
		}
		sender.setBalance(sender.getBalance()-amount);
			reciever.setBalance(reciever.getBalance()+amount);
			
		accountRepository.save(sender);
		accountRepository.save(reciever);
		saveTransaction(sender,
				"Transfer_Debit"
				,amount);
		saveTransaction(reciever,
				"Transfer_Credit"
				,amount);
		log.info("Transfer successful. Amount : {}",amount);
		
		
		return "Transfer Sucessfully";
	}

	
	private void saveTransaction(Account account,
            String type,
            Double amount) {

            Transaction transaction = new Transaction();

                transaction.setTransactionType(type);
                transaction.setAmount(amount);
                transaction.setTransactionDate(LocalDateTime.now());
                transaction.setAccount(account);

                transactionRepository.save(transaction);
    }
	@Override
	public List<Transaction> getTransactionHistory(
	        Long accountId) {

	    return transactionRepository
	            .findByAccountAccountId(accountId);
	}

}


