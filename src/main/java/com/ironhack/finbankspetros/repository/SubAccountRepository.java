package com.ironhack.finbankspetros.repository;

import com.ironhack.finbankspetros.model.SubAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface SubAccountRepository extends JpaRepository<SubAccount, Long> {
    Optional<SubAccount> findByIban(String iban);
}
