package com.business.MoneyManager.dto;

import java.math.BigDecimal;

import com.business.MoneyManager.models.enums.TransactionType;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CreateTransactionRequest {
    @NotNull
    private Long partyId;
    @NotNull
    @Positive
    private BigDecimal amt;
    @NotNull
    private TransactionType transactionType;
    private String description;
}
