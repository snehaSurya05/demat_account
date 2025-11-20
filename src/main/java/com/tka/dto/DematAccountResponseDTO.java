package com.tka.dto;

public class DematAccountResponseDTO {
	private String accountNumber;
    private String holderName;
    private String accountStatus;
    
    public DematAccountResponseDTO() {
    	
    }

	public DematAccountResponseDTO(String accountNumber, String holderName, String accountStatus) {
		super();
		this.accountNumber = accountNumber;
		this.holderName = holderName;
		this.accountStatus = accountStatus;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getHolderName() {
		return holderName;
	}

	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}

	public String getAccountStatus() {
		return accountStatus;
	}

	public void setAccountStatus(String accountStatus) {
		this.accountStatus = accountStatus;
	}

	@Override
	public String toString() {
		return "DematAccountResponseDTO [accountNumber=" + accountNumber + ", holderName=" + holderName
				+ ", accountStatus=" + accountStatus + "]";
	}
    
}
