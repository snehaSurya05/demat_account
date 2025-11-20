package com.tka.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dto.DematAccountResponseDTO;
import com.tka.entity.DematAccount;
import com.tka.exception.ResourceNotFoundException;
import com.tka.repository.DematAccountRepository;

import ch.qos.logback.core.model.Model;

@Service
public class DematAccountService {

	@Autowired
	DematAccountRepository accountRepository;
	
	@Autowired
	ModelMapper mapper;

	public String createUpdateAccount(DematAccount account) {
		String msg = "";
		try {
			if (account.getId() > 0) {
				msg = "Account Updated";
			} else {
				msg = "Account Created";
			}
			LocalDateTime openingDate = LocalDateTime.now();
			account.setOpeningDate(openingDate.toString());
			accountRepository.save(account);

		} catch (Exception e) {
			msg = "Something went Wrong";
		}
		return msg;
	}

	public Optional<DematAccount> getAccount(int id) {
		Optional<DematAccount> acc = accountRepository.findById(id);
		return acc;

	}

	public String deleteAccount(int id) {
		try {
			Optional<DematAccount> account = getAccount(id);
			if (account.isPresent()) {
				accountRepository.delete(account.get());
				return "Account Deleted";
			} else {
				return "Account Not Exist to delete";
			}
		} catch (Exception e) {
			e.printStackTrace();
			return "Something went wrong";

		}

	}

	public List<DematAccount> getAllAccounts() {
		List<DematAccount> allAccounts = accountRepository.findAll();
		return allAccounts;
	}

	public Optional<DematAccount> getAccountByPan(String pan) {
		Optional<DematAccount> account = accountRepository.findByPanNumber(pan);
		return account;
	}

	public List<DematAccount> getAccountBystatus_broker(String status, String broker) {
		List<DematAccount> list = accountRepository.findByaccountStatusAndBrokerName(status, broker);
		return list;
	}

	public List<DematAccount> getAccountByholderName(String holderName) {
		List<DematAccount> list = accountRepository.findByholderName(holderName);
		return list;
	}

	public String updateAccountStatus(int id, String status) {
		 try {
		        Optional<DematAccount> account = accountRepository.findById(id);

		        if (account.isPresent()) {
		            DematAccount acc = account.get();
		            acc.setAccountStatus(status);  // assumes your entity has a field named 'accountStatus'
		            accountRepository.save(acc);
		            return "Account status updated successfully.";
		        } else {
		            return "Account not found for ID: " + id;
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		        return "Something went wrong while updating status.";
		    }
	}

	public DematAccountResponseDTO getAccountDT0(int id) {
		Optional<DematAccount> acc = accountRepository.findById(id);
		if(acc.isPresent()) {
			DematAccount entity = acc.get();
			DematAccountResponseDTO dto= mapper.map(entity,DematAccountResponseDTO.class);
			return dto;
		}else {
			throw new ResourceNotFoundException("Account not found for id"+ id);
		}
		
	}
}
