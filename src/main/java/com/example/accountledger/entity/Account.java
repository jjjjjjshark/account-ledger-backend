package com.example.accountledger.entity; //同initial的package

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class Account {

    @Id //PK
    @GeneratedValue(strategy = GenerationType.IDENTITY) //自動遞增
    private Long id;

    @Column(unique = true, nullable = false) //帳號不可重複
    private String accountNumber; //帳號
    private String ownerName; //用戶姓名
    private BigDecimal balance; //餘額

    // Getter / Setter, 轉換資料 <> 物件
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
}