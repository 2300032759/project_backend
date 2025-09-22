package com.klu.bank.controller;

import com.klu.bank.entity.Transaction;
import com.klu.bank.service.BankService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "http://localhost:5173")
public class TransactionController {

    private final BankService bankService;

    public TransactionController(BankService bankService) {
        this.bankService = bankService;
    }

    @GetMapping
    public List<Transaction> getTransactions() {
        return bankService.getTransactions();
    }

    @PostMapping("/transfer")
    public String transferFunds(@RequestParam String fromAccount,
                                @RequestParam String toAccount,
                                @RequestParam double amount,
                                @RequestParam(required = false) String note) {
        bankService.transfer(fromAccount, toAccount, amount, note);
        return "Transfer successful!";
    }
}
