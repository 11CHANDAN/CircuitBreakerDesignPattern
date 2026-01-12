package com.circuitbreaker.fundtransfer.feign.client.bt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.circuitbreaker.fundtransfer.model.BankRatesDo;

@Component
public class BankTransferFeignClientHelper {
	
	@Autowired
	private BankTransferFeignClient bankTransferFeignClient;
	
	public BankRatesDo getBankRate(BankRatesDo bankRatesDo) {
		bankRatesDo = bankTransferFeignClient.processBankTransfer(bankRatesDo).getBody();
		return bankRatesDo;
	}

}
