package com.example.accountledger.dto;

import java.time.LocalDateTime;

// 統一 API 回應格式，成功/失敗都帶 status code
public class ApiResponse<T> {

    private int status;      // HTTP 狀態碼
    private String msg;      // 訊息
    private T data;          // 回傳資料 (失敗時為 null)
    private LocalDateTime timestamp;

    public ApiResponse(int status, String msg, T data) {
        this.status = status;
        this.msg = msg;
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getMsg() { return msg; }
    public void setMsg(String msg) { this.msg = msg; }

    public T getData() { return data; }
    public void setData(T data) { this.data = data; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
