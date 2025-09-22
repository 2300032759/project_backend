package com.klu.bank.service;

import com.klu.bank.entity.Account;
import com.klu.bank.entity.Transaction;
import com.klu.bank.repository.AccountRepository;
import com.klu.bank.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BankService {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private TransactionRepository txRepo;

    // ✅ Create Account
    public Account createAccount(Account account) {
        return accountRepo.save(account);
    }

    public List<Account> getAccounts() {
        return accountRepo.findAll();
    }

    public List<Transaction> getTransactions() {
        return txRepo.findAll();
    }

    @Transactional
    public void transfer(String fromAccount, String toAccount, double amount, String note) {
        if (fromAccount.equals(toAccount)) {
            throw new RuntimeException("Cannot transfer to same account");
        }

        Account from = accountRepo.findById(fromAccount)
                .orElseThrow(() -> new RuntimeException("From account not found"));

        Account to = accountRepo.findById(toAccount)
                .orElseThrow(() -> new RuntimeException("To account not found"));

        if (from.getBalance() < amount) {
            throw new RuntimeException("Insufficient funds");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        accountRepo.save(from);
        accountRepo.save(to);

        Transaction tx = new Transaction();
        tx.setDate(LocalDateTime.now());
        tx.setFromAccount(fromAccount);
        tx.setToAccount(toAccount);
        tx.setAmount(amount);
        tx.setNote(note);

        txRepo.save(tx);
    }
}
