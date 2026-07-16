package com.example.accountledger.repository;

import com.example.accountledger.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

//Jpa Repository<Entity, PK>泛型, entity, PK的型別
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByAccountNumber(String accountNumber); //自訂查詢方法 (findBy + 欄位名稱)
}