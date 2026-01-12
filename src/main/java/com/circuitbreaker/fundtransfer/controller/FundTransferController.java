package com.circuitbreaker.fundtransfer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.circuitbreaker.fundtransfer.model.FundTransferDo;
import com.circuitbreaker.fundtransfer.service.FundTransferService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;


@RestController
public class FundTransferController {
	
	@Autowired
	FundTransferService fundTransferService;
	
	@PostMapping("/processTnx")
	@CircuitBreaker(name = "rateservice", fallbackMethod = "processFailedTransaction")
	public ResponseEntity<FundTransferDo> processFundTransfer(@RequestBody FundTransferDo fundTransferReq) {
		return new ResponseEntity<FundTransferDo>(fundTransferService.processFunds(fundTransferReq), HttpStatus.OK);
	}
	
	public ResponseEntity<FundTransferDo> processFailedTransaction(FundTransferDo fundTransferReq, Exception e) {
		return new ResponseEntity<FundTransferDo>(fundTransferService.processFailedTransaction(fundTransferReq), HttpStatus.OK);
	}
}
