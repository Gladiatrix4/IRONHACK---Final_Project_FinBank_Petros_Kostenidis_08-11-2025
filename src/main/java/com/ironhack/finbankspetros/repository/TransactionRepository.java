package com.ironhack.finbankspetros.repository;

import com.ironhack.finbankspetros.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    @Query("SELECT t FROM Transaction t WHERE t.subAccount.account.myUser.id = :userId")
    List<Transaction> getTransactionsByMyUser(@Param("userId") long userId);

    @Query("SELECT t FROM Transaction t WHERE t.subAccount.account.id = :accountId")
    List<Transaction> getTransactionsByAccount(@Param("accountId") long accountId);

    @Query("SELECT t FROM Transaction t WHERE t.subAccount.id = :subAccountId")
    List<Transaction> getTransactionsBySubAccount(@Param("subAccountId") long subAccountId);

}
