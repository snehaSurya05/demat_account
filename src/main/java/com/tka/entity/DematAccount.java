package com.tka.entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class DematAccount {
@Id
@GeneratedValue(strategy= GenerationType.IDENTITY)
	private int id;
	@Column(unique=true,nullable = false)
	private String accountNumber;
	@Column(nullable = false)
	private String holderName;
	@Column(unique=true,nullable = false)
	private String panNumber;
	@Column(nullable = false)
	private String brokerName;
	private String openingDate;
	@Column(nullable = false)
	private String accountStatus="Active";
	
	
	public DematAccount() {
		
	}


	public DematAccount(int id, String accountNumber, String holderName, String panNumber, String brokerName,
			String openingDate, String accountStatus) {
		super();
		this.id = id;
		this.accountNumber = accountNumber;
		this.holderName = holderName;
		this.panNumber = panNumber;
		this.brokerName = brokerName;
		this.openingDate = openingDate;
		this.accountStatus = accountStatus;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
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


	public String getPanNumber() {
		return panNumber;
	}


	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}


	public String getBrokerName() {
		return brokerName;
	}


	public void setBrokerName(String brokerName) {
		this.brokerName = brokerName;
	}


	public String getOpeningDate() {
		return openingDate;
	}


	public void setOpeningDate(String openingDate) {
		this.openingDate = openingDate;
	}


	public String getAccountStatus() {
		return accountStatus;
	}


	public void setAccountStatus(String accountStatus) {
		this.accountStatus = accountStatus;
	}


	@Override
	public String toString() {
		return "DematAccount [id=" + id + ", accountNumber=" + accountNumber + ", holderName=" + holderName
				+ ", panNumber=" + panNumber + ", brokerName=" + brokerName + ", openingDate=" + openingDate
				+ ", accountStatus=" + accountStatus + "]";
	}
	
}
