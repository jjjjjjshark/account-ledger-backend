package com.example.accountledger.service;

import com.example.accountledger.entity.Account;
import com.example.accountledger.exception.InsufficientBalanceException;
import com.example.accountledger.exception.InvalidAmountException;
import com.example.accountledger.repository.AccountRepository;
import com.example.accountledger.repository.TransactionRecordRepository;
import org.junit.jupiter.api.Test; // 測試框架
import org.junit.jupiter.api.extension.ExtendWith; // 注入mock物件
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class) // JUnit搭配 Mockito extension
class TransactionServiceTest {

    @Mock // 不會真的call DB
    private AccountRepository accountRepository;

    @Mock
    private TransactionRecordRepository transactionRecordRepository;

    @InjectMocks
    private TransactionService transactionService;

    @Test // deposit (獨立的test case)
    void deposit_increaseBalance() { // 被測試方法_預期行為(expected behavior)
        Account account = new Account();
        account.setId(1L);
        account.setAccountNumber("1001");
        account.setBalance(new BigDecimal("100"));

        when(accountRepository.findByAccountNumber("1001")).thenReturn(Optional.of(account)); // 呼叫accountRepository.findByAccountNumber("1001")時，回傳account
        when(transactionRecordRepository.save(any())).thenAnswer(i -> i.getArgument(0)); // 呼叫transactionRecordRepository.save(any())時，回傳傳入的argument(TransactionRecord)

        // 執行被測試方法
        transactionService.deposit("1001", new BigDecimal("50")); // 回傳預設的餘額100 + 50 = 150

        // 驗證結果 (預期,實際)
        assertEquals(new BigDecimal("150"), account.getBalance()); 
    }

    @Test // withdraw
    void withdraw_throwException_whenInsufficientBalance() {
        Account account = new Account();
        account.setId(1L);
        account.setAccountNumber("1001");
        account.setBalance(new BigDecimal("30"));

        when(accountRepository.findByAccountNumber("1001")).thenReturn(Optional.of(account));

        // 預期應拋出InsufficientBalanceException，若有則pass
        assertThrows(InsufficientBalanceException.class, () -> {
            transactionService.withdraw("1001", new BigDecimal("50"));
        });

        // 預期餘額不變
        assertEquals(new BigDecimal("30"), account.getBalance());
    }

    @Test // deposit
    void deposit_shouldThrowException_whenAmountIsZeroOrNegative() {
      // deposit 中會先判斷存款金額，因此不須準備repository mock
      
        assertThrows(InvalidAmountException.class, () -> {
            transactionService.deposit("1001", BigDecimal.ZERO);
        });
    }
}