package com.atlas.bank.atlas_bank.transaction.dto;

import org.mapstruct.Mapper;

import com.atlas.bank.atlas_bank.transaction.model.Transaction;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

	
	
	//Transaction toEntity(CreateTransactionRequest request);
	
	
	TransactionResponse toResponse(Transaction transaction);
}
