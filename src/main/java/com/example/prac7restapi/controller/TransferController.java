package com.example.prac7restapi.controller;

import com.example.prac7restapi.dto.TransferRequest;
import com.example.prac7restapi.repository.AccountRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/transfers")
public class TransferController {

    private final AccountRepository accountRepository;

    public TransferController(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @PostMapping
    public Map<String, String> transfer(
            @Valid @RequestBody TransferRequest request) {

        accountRepository.transfer(
                request.fromAccountId(),
                request.toAccountId(),
                request.amountGrams()
        );

        return Map.of("message", "Перевод успешно выполнен");
    }

    @PostMapping("/test-db-error")
    public Map<String, String> testDatabaseError() {
        accountRepository.simulateDatabaseError();
        return Map.of("message", "OK");
    }
}