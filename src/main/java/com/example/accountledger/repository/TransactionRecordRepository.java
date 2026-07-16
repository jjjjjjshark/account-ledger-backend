package com.example.accountledger.repository;

import com.example.accountledger.entity.TransactionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRecordRepository extends JpaRepository<TransactionRecord, Long> {
    List<TransactionRecord> findByAccountId(Long accountId); //自訂查詢方法 (findBy + 欄位名稱)
}