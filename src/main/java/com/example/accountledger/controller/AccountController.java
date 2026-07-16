package com.example.accountledger.controller;

import com.example.accountledger.entity.Account;
import com.example.accountledger.entity.TransactionRecord;
import com.example.accountledger.repository.AccountRepository;
import com.example.accountledger.repository.TransactionRecordRepository;
import com.example.accountledger.exception.AccountNotFoundException;
import com.example.accountledger.exception.DuplicateAccountException;
import com.example.accountledger.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController  //controller + responsebody(json)
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountRepository accountRepository;
    private final TransactionRecordRepository transactionRecordRepository;

    public AccountController(AccountRepository accountRepository, TransactionRecordRepository transactionRecordRepository) {
        this.accountRepository = accountRepository;
        this.transactionRecordRepository = transactionRecordRepository;
    }

    @PostMapping
    // 反序列化(Deserialization) -> 物件 <> json
    public ResponseEntity<ApiResponse<Account>> createAccount(@RequestBody Account account) {
        accountRepository.findByAccountNumber(account.getAccountNumber()).ifPresent(a -> {
            throw new DuplicateAccountException("帳號已存在"); //帳號不可重複
        });
        account.setBalance(BigDecimal.ZERO); //預設餘額為0
        Account saved = accountRepository.save(account); //若無id,則新增;若有id,則更新
        ApiResponse<Account> body = new ApiResponse<>(HttpStatus.CREATED.value(), "開戶成功", saved);
        return ResponseEntity.status(HttpStatus.CREATED).body(body); // 201 Created
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<ApiResponse<Account>> getAccount(@PathVariable String accountNumber) { //@PathVariable: 從url中取得帳號，綁定到accountNumber參數
        Account account = accountRepository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new AccountNotFoundException("帳戶不存在")); //若找不到， throw exception避免NPE
        ApiResponse<Account> body = new ApiResponse<>(HttpStatus.OK.value(), "查詢成功", account);
        return ResponseEntity.ok(body); // 200 OK
    }

    @GetMapping("/{accountNumber}/transactions")
    public ResponseEntity<ApiResponse<List<TransactionRecord>>> getTransactions(@PathVariable String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new AccountNotFoundException("帳戶不存在"));
        List<TransactionRecord> records = transactionRecordRepository.findByAccountId(account.getId());
        ApiResponse<List<TransactionRecord>> body = new ApiResponse<>(HttpStatus.OK.value(), "查詢成功", records);
        return ResponseEntity.ok(body); // 200 OK
    }

}