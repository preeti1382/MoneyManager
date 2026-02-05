package com.business.MoneyManager.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.business.MoneyManager.dto.CreateTransactionRequest;
import com.business.MoneyManager.models.Transaction;
import com.business.MoneyManager.services.TransactionService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<Transaction> addTransaction(@Valid @RequestBody CreateTransactionRequest transactionRequest,
            Authentication authentication) {
        Transaction transaction = transactionService.addTransaction(transactionRequest.getPartyId(),
                transactionRequest.getAmt(), transactionRequest.getTransactionType(),
                transactionRequest.getDescription(), authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(transaction);
    }

    @GetMapping("/party/{partyName}")
    public List<Transaction> getTransactionsForParty(@PathVariable String partyName, Authentication authentication) {
        return transactionService.getAllTransactionsForParty(partyName, authentication.getName());
    }

    @GetMapping("/party/{partyName}/balance")
    public BigDecimal getBalanceForParty(@PathVariable String partyName, Authentication authentication) {
        return transactionService.getBalanceForParty(partyName, authentication.getName());
    }
}
