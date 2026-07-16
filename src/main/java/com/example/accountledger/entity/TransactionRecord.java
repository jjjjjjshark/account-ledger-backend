package com.example.accountledger.entity;

import jakarta.persistence.*; //JPA annotation
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class TransactionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne //多筆 TransactionRecord 對應到一個 Account
    @JoinColumn(name = "account_id") //foreign key
    private Account account;

    @Enumerated(EnumType.STRING) //enum用string表示(原預設:0/1)
    private TransactionType type;

    private BigDecimal amount; //交易金額
    private BigDecimal balanceBefore; //交易前餘額
    private BigDecimal balanceAfter; //交易後餘額
    private LocalDateTime createdAt; //交易時間

    // Getter / Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Account getAccount() { return account; }
    public void setAccount(Account account) { this.account = account; }

    public TransactionType getType() { return type; }
    public void setType(TransactionType type) { this.type = type; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public BigDecimal getBalanceBefore() { return balanceBefore; }
    public void setBalanceBefore(BigDecimal balanceBefore) { this.balanceBefore = balanceBefore; }

    public BigDecimal getBalanceAfter() { return balanceAfter; }
    public void setBalanceAfter(BigDecimal balanceAfter) { this.balanceAfter = balanceAfter; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}