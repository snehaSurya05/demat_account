package com.tka.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tka.dto.DematAccountResponseDTO;
import com.tka.entity.DematAccount;
import com.tka.service.DematAccountService;

@RestController
public class DmatAccountController {

@Autowired
	DematAccountService accountService;

	@PostMapping(value = "/create-update-account")
	public String createOrUpdateAccount(@RequestBody DematAccount account) {

		String msg = accountService.createUpdateAccount(account);
		return msg;
	}

	@GetMapping("get-account")
	public Optional<DematAccount> getAccount(@RequestParam int id) {
		Optional<DematAccount> account = accountService.getAccount(id);
		return account;
	}

	@DeleteMapping("/delete-account/{id}")
	public String deleteAccount(@PathVariable int id) {
		String msg = accountService.deleteAccount(id);
		return msg;
	}

	@GetMapping("/get-all-account")
	public List<DematAccount> getAllAccounts() {
		List<DematAccount> allAccounts = accountService.getAllAccounts();
		return allAccounts;

	}

	@GetMapping("/get-account-by-status_broker")
	public List<DematAccount> getAccountsBystatus_broker(@RequestParam String status, @RequestParam String broker) {
		List<DematAccount> list = accountService.getAccountBystatus_broker(status, broker);
		return list;
	}
	
    @GetMapping("/get-account-by-holder")
    public List<DematAccount> getAccountByholderName(@RequestParam String holderName) {
        return accountService.getAccountByholderName(holderName);
    }

  
    @PutMapping("/update-status/{id}")
    public String updateAccountStatus(@PathVariable int id, @RequestParam String status) {
        return accountService.updateAccountStatus(id, status);
    }

  
    
    
    @GetMapping("/get-account-dto")
    public DematAccountResponseDTO getAccountDTO(@RequestParam int id) {
        return accountService.getAccountDT0(id);
    }
}
