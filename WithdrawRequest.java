package com.example.demo.dto;

import lombok.Data;

@Data
public class WithdrawRequest {
	
	private Long accountId;
	
	private double amount;
	

}
