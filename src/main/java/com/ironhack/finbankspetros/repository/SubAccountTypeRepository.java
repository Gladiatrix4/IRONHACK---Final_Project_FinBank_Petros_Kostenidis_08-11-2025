package com.ironhack.finbankspetros.repository;

import com.ironhack.finbankspetros.model.SubAccountType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubAccountTypeRepository extends JpaRepository<SubAccountType, Long> {
    SubAccountType findByName(String name);
}
