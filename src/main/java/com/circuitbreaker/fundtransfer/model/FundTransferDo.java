package com.circuitbreaker.fundtransfer.model;

import lombok.Data;

@Data
public class FundTransferDo {

	private Long tnxId;

	private String accountFrom;

	private String accountTo;

	private String benfName;
	
	private Long amount;

	private String ifscCode;

}
