package com.example.demo.dto;

import lombok.Data;

@Data
public class DepositRequest {
	
	private Long accountId;
	
	private double amount;

}
