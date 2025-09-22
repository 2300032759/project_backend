package com.klu.bank.controller;

import com.klu.bank.entity.Account;
import com.klu.bank.service.BankService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "http://localhost:5173")
public class AccountController {

    private final BankService bankService;

    public AccountController(BankService bankService) {
        this.bankService = bankService;
    }

    @GetMapping
    public List<Account> getAccounts() {
        return bankService.getAccounts();
    }

    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return bankService.createAccount(account);
    }
}
