package com.business.MoneyManager.services;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.business.MoneyManager.models.Party;
import com.business.MoneyManager.models.Transaction;
import com.business.MoneyManager.models.enums.TransactionType;
import com.business.MoneyManager.repository.PartyRepository;
import com.business.MoneyManager.repository.TransactionRepository;

@Service
public class TransactionService {
    private final PartyRepository partyRepository;
    private final TransactionRepository transactionRepository;

    public TransactionService(PartyRepository partyRepository, TransactionRepository transactionRepository) {
        this.partyRepository = partyRepository;
        this.transactionRepository = transactionRepository;
    }

    public Transaction addTransaction(Long partyId, BigDecimal amt, TransactionType transactionType,
            String description, String email) {
        Party party = partyRepository.findByIdAndEmail(partyId, email).orElseThrow(() -> new RuntimeException("Party not found for user!"));
        Transaction transaction = new Transaction();
        transaction.setAmount(amt);
        transaction.setTransactionType(transactionType);
        transaction.setDescription(description);
        transaction.setParty(party);
        return transactionRepository.save(transaction);
    }

    public List<Transaction> getAllTransactionsForParty(String partyName, String email) {
        Party party = partyRepository.findByNameAndEmail(partyName, email).orElseThrow(() -> new RuntimeException("Party not found for user!"));
        return transactionRepository.findByParty(party);
    }

    public BigDecimal getBalanceForParty(String partyName, String email) {
        Party party = partyRepository.findByNameAndEmail(partyName, email).orElseThrow(() -> new RuntimeException("Party not found for user!"));
        BigDecimal billAmt = BigDecimal.ZERO;
        BigDecimal paymentAmt = BigDecimal.ZERO;
        List<Transaction> transactions = transactionRepository.findByParty(party);
        for (Transaction t : transactions) {
            if (t.getTransactionType() == TransactionType.BILL) {
                billAmt = billAmt.add(t.getAmount());
            } else {
                paymentAmt = paymentAmt.add(t.getAmount());
            }
        }
        return billAmt.subtract(paymentAmt);
    }
}
