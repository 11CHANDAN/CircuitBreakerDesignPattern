package com.circuitbreaker.fundtransfer.feign.client.bt;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.circuitbreaker.fundtransfer.model.BankRatesDo;

@FeignClient(name = "BankRates", url = "http://localhost:666/bt/v1")
public interface BankTransferFeignClient {
	
	@PostMapping("/processTnx")
	public ResponseEntity<BankRatesDo> processBankTransfer(@RequestBody BankRatesDo bankRatesDo);
}
