package com.banking.transactionservice.service;

import com.banking.transactionservice.model.Transaction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    private final Map<String, Transaction> transactions = new ConcurrentHashMap<>();

    public TransactionService() {
        // Initialize with some sample data
        Transaction tx1 = new Transaction("TX001", "1", "2", new BigDecimal("100.00"), "TRANSFER", "Sample transfer");
        tx1.setStatus("COMPLETED");
        Transaction tx2 = new Transaction("TX002", "2", "3", new BigDecimal("250.00"), "TRANSFER", "Another transfer");
        tx2.setStatus("COMPLETED");

        transactions.put("TX001", tx1);
        transactions.put("TX002", tx2);
    }

    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions.values());
    }

    public Transaction getTransactionById(String transactionId) {
        return transactions.get(transactionId);
    }

    public List<Transaction> getTransactionsByAccount(String accountId) {
        return transactions.values().stream()
                .filter(tx -> accountId.equals(tx.getFromAccountId()) || accountId.equals(tx.getToAccountId()))
                .collect(Collectors.toList());
    }

    public Transaction createTransaction(Transaction transaction) {
        if (transaction.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        String id = "TX" + String.format("%03d", transactions.size() + 1);
        transaction.setTransactionId(id);
        transaction.setStatus("COMPLETED");
        transactions.put(id, transaction);
        return transaction;
    }

    public Transaction transfer(String fromAccountId, String toAccountId, BigDecimal amount, String description) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }

        if (fromAccountId.equals(toAccountId)) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }

        Transaction transaction = new Transaction(null, fromAccountId, toAccountId, amount, "TRANSFER", description);
        return createTransaction(transaction);
    }
}
