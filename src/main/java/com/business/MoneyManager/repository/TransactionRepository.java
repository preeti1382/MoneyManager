package com.business.MoneyManager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.business.MoneyManager.models.Party;
import com.business.MoneyManager.models.Transaction;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByParty(Party party); // get all transactions for mentioned suuplier / client
}
