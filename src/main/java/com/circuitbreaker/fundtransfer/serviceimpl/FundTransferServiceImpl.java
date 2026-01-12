package com.circuitbreaker.fundtransfer.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.circuitbreaker.fundtransfer.entity.FundTransferEntity;
import com.circuitbreaker.fundtransfer.feign.client.bt.BankTransferFeignClientHelper;
import com.circuitbreaker.fundtransfer.model.BankRatesDo;
import com.circuitbreaker.fundtransfer.model.FundTransferDo;
import com.circuitbreaker.fundtransfer.repo.FundTransferRepo;
import com.circuitbreaker.fundtransfer.service.FundTransferService;

@Service
public class FundTransferServiceImpl implements FundTransferService {
	
	@Autowired
	private FundTransferRepo fundTransferRepo;
	
	@Autowired
	private BankTransferFeignClientHelper bankTransferFeignClientHelper;

	@Override
	public FundTransferDo processFunds(FundTransferDo fundTransferDo) {
		BankRatesDo bankRatesDo = bankTransferFeignClientHelper.getBankRate(covertFundsToBankTransfer(fundTransferDo));
		fundTransferDo.setAmount(bankRatesDo.getAmount());
		
		FundTransferEntity fundTransferEntity = convertFundTransferDoToEntity(fundTransferDo);
		fundTransferEntity = fundTransferRepo.save(fundTransferEntity);
		return convertFundTransferEntityToDo(fundTransferEntity);
	}
	
	public BankRatesDo covertFundsToBankTransfer(FundTransferDo fundTransferDo) {
		BankRatesDo bankRatesDo = new BankRatesDo();
		
		bankRatesDo.setAccountFrom(fundTransferDo.getAccountFrom());
		bankRatesDo.setAccountTo(fundTransferDo.getAccountTo());
		bankRatesDo.setAmount(fundTransferDo.getAmount());
		
		return bankRatesDo;
	}
	
	public FundTransferEntity convertFundTransferDoToEntity(FundTransferDo fundTransferDo) {
		FundTransferEntity fundTransferEntity = new FundTransferEntity();
		fundTransferEntity.setAccountFrom(fundTransferDo.getAccountFrom());
		fundTransferEntity.setAccountTo(fundTransferDo.getAccountTo());
		fundTransferEntity.setBenfName(fundTransferDo.getBenfName());
		fundTransferEntity.setIfscCode(fundTransferDo.getIfscCode());
		fundTransferEntity.setAmount(fundTransferDo.getAmount());
		fundTransferEntity.setTnxId(fundTransferDo.getTnxId());
		
		return fundTransferEntity;
	}
	
	public FundTransferDo convertFundTransferEntityToDo(FundTransferEntity fundTransferEntity) {
	    FundTransferDo fundTransferDo = new FundTransferDo();

	    fundTransferDo.setAccountFrom(fundTransferEntity.getAccountFrom());
	    fundTransferDo.setAccountTo(fundTransferEntity.getAccountTo());
	    fundTransferDo.setBenfName(fundTransferEntity.getBenfName());
	    fundTransferDo.setIfscCode(fundTransferEntity.getIfscCode());
	    fundTransferDo.setTnxId(fundTransferEntity.getTnxId());
	    fundTransferDo.setAmount(fundTransferEntity.getAmount());

	    return fundTransferDo;
	}

	@Override
	public FundTransferDo processFailedTransaction(FundTransferDo fundTransferDo) {
		Long amount = fundTransferDo.getAmount();
		Long deductTanxMoney = amount * 2/100;
		fundTransferDo.setAmount(amount - deductTanxMoney);
		
		FundTransferEntity fundTransferEntity = convertFundTransferDoToEntity(fundTransferDo);
		fundTransferEntity = fundTransferRepo.save(fundTransferEntity);
		return convertFundTransferEntityToDo(fundTransferEntity);
	}

	
}
