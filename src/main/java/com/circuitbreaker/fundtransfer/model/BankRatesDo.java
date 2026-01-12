package com.circuitbreaker.fundtransfer.model;

import lombok.Data;

@Data
public class BankRatesDo {
	
	private Long amount;
	
	private String accountFrom;
	
	private String accountTo;

}
