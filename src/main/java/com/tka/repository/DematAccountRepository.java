package com.tka.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tka.entity.DematAccount;



	@Repository
	public interface DematAccountRepository extends JpaRepository<DematAccount,Integer>{
		public Optional<DematAccount> findByPanNumber(String pan);
		
		public List<DematAccount> findByaccountStatusAndBrokerName(String status,String broker);

		public List<DematAccount> findByholderName(String holderName);

		public List<DematAccount> findByOpeningDateAfter(String date);

	

		

		
	}

	