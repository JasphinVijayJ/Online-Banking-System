package com.obs.controller;

import com.obs.dto.TransferRequest;
import com.obs.enums.ErrorMessage;
import com.obs.exception.InvalidAmountException;
import com.obs.model.Transaction;
import com.obs.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/obs/transactions")
public class TransactionController {

    //	Since your TransactionController class has only one constructor, you can omit @Autowired
    private TransactionService transactionService;

    //	Constructor Injection
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/deposit/{accountNumber}/{amount}")
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction depositMoney(@PathVariable String accountNumber, @PathVariable Double amount) {

        if (amount == null || amount < 1) {
            throw new InvalidAmountException(ErrorMessage.INVALID_DEPOSIT_AMOUNT.getMessage());
        }
        return transactionService.depositMoney(accountNumber, amount);
    }

    @PostMapping("/withdraw")
    public Transaction withdrawMoney(@Valid @RequestBody Transaction transaction) {

        if (transaction.getAmount() == null || transaction.getAmount() < 1) {
            throw new InvalidAmountException(ErrorMessage.INVALID_WITHDRAW_AMOUNT.getMessage());
        }
        return transactionService.withdrawMoney(transaction.getAccountNumber(), transaction.getAmount());
    }

    @PostMapping("/transfer")
    @ResponseStatus(HttpStatus.CREATED)
    public String transferMoney(@Valid @RequestBody TransferRequest transferRequest) {

        if (transferRequest.getAmount() == null || transferRequest.getAmount() < 1) {
            throw new InvalidAmountException(ErrorMessage.INVALID_TRANSFER_AMOUNT.getMessage());
        }
        return transactionService.transferMoney(transferRequest);
    }

    @GetMapping("/allTransactions")
    public List<Transaction> getAllTransactionHistory() {
        return transactionService.getAllTransactionHistory();
    }

    @GetMapping("/{accountNumber}")
    public List<Transaction> getTransactionHistoryByAccountNumber(@PathVariable String accountNumber) {
        return transactionService.getTransactionHistoryByAccountNumber(accountNumber);
    }
}