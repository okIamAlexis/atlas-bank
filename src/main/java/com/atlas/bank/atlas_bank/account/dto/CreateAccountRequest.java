package com.atlas.bank.atlas_bank.account.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class CreateAccountRequest {
	
	private String accountNumber;
	private String ownerName;
	private String email;
	private String type; //SAVINGS, CHECKING, etc.
	private BigDecimal balance;

}
