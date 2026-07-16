package com.example.accountledger.controller;

import com.example.accountledger.entity.TransactionRecord;
import com.example.accountledger.service.TransactionService;
import com.example.accountledger.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;
    
    // constructor (注入service)
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/deposit")
    public ResponseEntity<ApiResponse<TransactionRecord>> deposit(@RequestBody Map<String, Object> request) {
        // 大專案會用DTO(Data Transfer Object)來封裝資料
        String accountNumber = request.get("accountNumber").toString();
        BigDecimal amount = new BigDecimal(request.get("amount").toString());

        TransactionRecord record = transactionService.deposit(accountNumber, amount);
        ApiResponse<TransactionRecord> body = new ApiResponse<>(HttpStatus.CREATED.value(), "存款成功", record);
        return ResponseEntity.status(HttpStatus.CREATED).body(body); // 201 Created
    }

    @PostMapping("/withdraw")
    public ResponseEntity<ApiResponse<TransactionRecord>> withdraw(@RequestBody Map<String, Object> request) {
        String accountNumber = request.get("accountNumber").toString();
        BigDecimal amount = new BigDecimal(request.get("amount").toString());

        TransactionRecord record = transactionService.withdraw(accountNumber, amount);
        ApiResponse<TransactionRecord> body = new ApiResponse<>(HttpStatus.CREATED.value(), "提款成功", record);
        return ResponseEntity.status(HttpStatus.CREATED).body(body); // 201 Created
    }
}