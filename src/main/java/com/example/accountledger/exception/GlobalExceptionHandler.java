package com.example.accountledger.exception;

import com.example.accountledger.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice // 全域異常處理
public class GlobalExceptionHandler {

    @ExceptionHandler(InsufficientBalanceException.class) // 餘額不足
    public ResponseEntity<ApiResponse<Object>> handleInsufficientBalance(InsufficientBalanceException e) {
        ApiResponse<Object> error = new ApiResponse<>(HttpStatus.BAD_REQUEST.value(), e.getMessage(), null); // 400
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(AccountNotFoundException.class) // 帳戶不存在
    public ResponseEntity<ApiResponse<Object>> handleAccountNotFound(AccountNotFoundException e) {
        ApiResponse<Object> error = new ApiResponse<>(HttpStatus.NOT_FOUND.value(), e.getMessage(), null); // 404
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(InvalidAmountException.class) // 無效金額
    public ResponseEntity<ApiResponse<Object>> handleInvalidAmount(InvalidAmountException e) {
        ApiResponse<Object> error = new ApiResponse<>(HttpStatus.BAD_REQUEST.value(), e.getMessage(), null); // 400
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(DuplicateAccountException.class) // 帳號重複
    public ResponseEntity<ApiResponse<Object>> handleDuplicateAccount(DuplicateAccountException e) {
        ApiResponse<Object> error = new ApiResponse<>(HttpStatus.CONFLICT.value(), e.getMessage(), null); // 409
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(Exception.class) // 處理其他異常
    public ResponseEntity<ApiResponse<Object>> handleGeneralException(Exception e) {
        ApiResponse<Object> error = new ApiResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "系統發生未預期的錯誤", null); // 500
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
