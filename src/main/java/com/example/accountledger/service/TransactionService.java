package com.example.accountledger.service;

import com.example.accountledger.entity.Account;
import com.example.accountledger.entity.TransactionRecord;
import com.example.accountledger.entity.TransactionType;
import com.example.accountledger.exception.AccountNotFoundException;
import com.example.accountledger.exception.InsufficientBalanceException;
import com.example.accountledger.exception.InvalidAmountException;
import com.example.accountledger.repository.AccountRepository;
import com.example.accountledger.repository.TransactionRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRecordRepository transactionRecordRepository;

    // 需同時操作兩個table，需先注入repository來操作資料庫
    public TransactionService(AccountRepository accountRepository, TransactionRecordRepository transactionRecordRepository) {
        this.accountRepository = accountRepository;
        this.transactionRecordRepository = transactionRecordRepository;
    }

    @Transactional //保證操作完整成功或完全不成功，維護資料一致性
    // 存款
    public TransactionRecord deposit(String accountNumber, BigDecimal amount) {
        // bigdecimal是object，不能直接和int(primitive type)比較
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("存款金額必須大於 0");
        }

        Account account = accountRepository.findByAccountNumber(accountNumber) // Optional<Account>
            .orElseThrow(() -> new AccountNotFoundException("帳戶不存在")); //lambda expression

        BigDecimal before = account.getBalance();
        BigDecimal after = before.add(amount); // 物件不能直接用+
        account.setBalance(after); // 改了物件value 尚未存入DB
        accountRepository.save(account); // update DB

        TransactionRecord record = new TransactionRecord();
        record.setAccount(account);
        record.setType(TransactionType.DEPOSIT);
        record.setAmount(amount);
        record.setBalanceBefore(before);
        record.setBalanceAfter(after);
        record.setCreatedAt(LocalDateTime.now());

        return transactionRecordRepository.save(record);
    }

    @Transactional
    // 提款
    public TransactionRecord withdraw(String accountNumber, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("提款金額必須大於 0");
        }

        Account account = accountRepository.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new AccountNotFoundException("帳戶不存在"));

        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException("餘額不足");
        }

        BigDecimal before = account.getBalance();
        BigDecimal after = before.subtract(amount);
        account.setBalance(after);
        accountRepository.save(account);

        TransactionRecord record = new TransactionRecord();
        record.setAccount(account);
        record.setType(TransactionType.WITHDRAW);
        record.setAmount(amount);
        record.setBalanceBefore(before);
        record.setBalanceAfter(after);
        record.setCreatedAt(LocalDateTime.now());

        return transactionRecordRepository.save(record);
    }
}