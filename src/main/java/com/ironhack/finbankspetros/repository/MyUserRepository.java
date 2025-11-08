package com.ironhack.finbankspetros.repository;

import com.ironhack.finbankspetros.model.MyUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MyUserRepository extends JpaRepository<MyUser, Long> {
    MyUser findByName(String name);
}
