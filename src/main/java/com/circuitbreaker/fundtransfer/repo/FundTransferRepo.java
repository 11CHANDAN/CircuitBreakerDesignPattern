package com.circuitbreaker.fundtransfer.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.circuitbreaker.fundtransfer.entity.FundTransferEntity;

@Repository
public interface FundTransferRepo extends JpaRepository<FundTransferEntity, Long>{
	
	
}
