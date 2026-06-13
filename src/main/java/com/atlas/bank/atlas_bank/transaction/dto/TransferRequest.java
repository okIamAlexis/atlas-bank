package com.atlas.bank.atlas_bank.transaction.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class TransferRequest {

	private Long fromAccountId;
	private Long toAccountId;
	private BigDecimal amount;
	
	
}
