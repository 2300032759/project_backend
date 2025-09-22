package com.klu.bank.controller;

import com.klu.bank.entity.Account;
import com.klu.bank.entity.Transaction;
import com.klu.bank.service.BankService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:5173")
public class DashboardController {

    private final BankService bankService;

    public DashboardController(BankService bankService) {
        this.bankService = bankService;
    }

    @GetMapping
    public Map<String, Object> getDashboard() {
        List<Account> accounts = bankService.getAccounts();
        List<Transaction> transactions = bankService.getTransactions();

        double totalBalance = accounts.stream()
                .mapToDouble(Account::getBalance)
                .sum();

        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("totalAccounts", accounts.size());
        dashboard.put("totalTransactions", transactions.size());
        dashboard.put("totalBalance", totalBalance);

        return dashboard;
    }
}
