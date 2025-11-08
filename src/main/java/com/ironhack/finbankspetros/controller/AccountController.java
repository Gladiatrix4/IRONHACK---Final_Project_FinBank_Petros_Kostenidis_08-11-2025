package com.ironhack.finbankspetros.controller;

import com.ironhack.finbankspetros.model.Account;
import com.ironhack.finbankspetros.model.SubAccount;
import com.ironhack.finbankspetros.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/account")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    //------------------------------------------------------------------------------------------------------------------

    //GET       -       Get All Accounts
    @GetMapping()
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    //GET       -       Get Account by ID
    @GetMapping("/id/{id}")
    public Optional<Account> getAccountById(@PathVariable long id) {
        return accountService.getAccountById(id);
    }

    //GET       -       Get Account by Name
    @GetMapping("/name/{name}")
    public List<Account> getAccountByName(@PathVariable String name) {
        return accountService.getAccountByName(name);
    }

    //PUT       -       Update Account
    @PutMapping("/id/{id}")
    public Account updateAccount(@PathVariable long id, @RequestBody Account account) {
        return accountService.updateAccount(id,account);
    }

    //DELETE    -       Delete Account
    @DeleteMapping("/id/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAccount(@PathVariable long id){
        accountService.deleteAccount(id);
    }

    //PUT       -       Add SubAccount to Account
    @PutMapping("/id/{id}/sub_accounts")
    public Account addSubAccountToAccount (@PathVariable long id, @RequestBody SubAccount subAccount){
        Account updatedAccount  = accountService.addSubAccountToAccount(id,subAccount);
        return ResponseEntity.ok(updatedAccount).getBody();
    }
}