package com.circuitbreaker.fundtransfer.service;

import com.circuitbreaker.fundtransfer.model.FundTransferDo;

public interface FundTransferService {

	FundTransferDo processFunds(FundTransferDo fundTransferDo);
	
	FundTransferDo processFailedTransaction(FundTransferDo fundTransferDo);
}
