package com.banking.accountservice.service;

import com.banking.accountservice.model.Account;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AccountService {

    private final Map<String, Account> accounts = new ConcurrentHashMap<>();

    public AccountService() {
        // Initialize with some sample data
        Account account1 = new Account("1", "ACC001", "John Doe", new BigDecimal("1000.00"), "SAVINGS");
        Account account2 = new Account("2", "ACC002", "Jane Smith", new BigDecimal("2500.00"), "CHECKING");
        Account account3 = new Account("3", "ACC003", "Bob Johnson", new BigDecimal("500.00"), "SAVINGS");

        accounts.put("1", account1);
        accounts.put("2", account2);
        accounts.put("3", account3);
    }

    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }

    public Account getAccountById(String accountId) {
        return accounts.get(accountId);
    }

    public Account createAccount(Account account) {
        String id = UUID.randomUUID().toString();
        account.setAccountId(id);
        accounts.put(id, account);
        return account;
    }

    public BigDecimal getBalance(String accountId) {
        Account account = accounts.get(accountId);
        return account != null ? account.getBalance() : null;
    }

    public Account updateBalance(String accountId, BigDecimal newBalance) {
        Account account = accounts.get(accountId);
        if (account != null) {
            account.setBalance(newBalance);
            return account;
        }
        return null;
    }
}
