package com.example.bankingsystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.bankingsystem.entity.Account;
import com.example.bankingsystem.repository.AccountRepository;

import java.util.List;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repo;

    public Account createAccount(Account account) {
        return repo.save(account);
    }

    public List<Account> getAllAccounts() {
        return repo.findAll();
    }

    public Account deposit(Long id, double amount) {
        Account acc = repo.findById(id).orElseThrow();
        acc.setBalance(acc.getBalance() + amount);
        return repo.save(acc);
    }

    public Account withdraw(Long id, double amount) {
        Account acc = repo.findById(id).orElseThrow();
        acc.setBalance(acc.getBalance() - amount);
        return repo.save(acc);
    }
}