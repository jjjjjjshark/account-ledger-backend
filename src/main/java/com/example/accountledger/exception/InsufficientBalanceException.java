package com.example.accountledger.exception;

public class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException(String message) {
        super(message); // 定義exception 情境，訊息由外部傳入
    }
}