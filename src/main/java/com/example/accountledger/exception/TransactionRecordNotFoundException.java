package com.example.accountledger.exception;

public class TransactionRecordNotFoundException extends RuntimeException {
    public TransactionRecordNotFoundException(String message) {
        super(message);
    }
}