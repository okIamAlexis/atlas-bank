package com.atlas.bank.atlas_bank.account.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class AccountResponse {

	private Long id;
	private String accountNumber;
	private String ownerName;
	private String email;
	private String type; //SAVINGS, CHECKING, etc.
	private BigDecimal balance;
	private String status; //ACTIVE, INACTIVE, CLOSED, etc.
	private LocalDateTime createdAt;
	
}
