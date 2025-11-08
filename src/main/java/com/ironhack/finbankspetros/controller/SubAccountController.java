package com.ironhack.finbankspetros.controller;

import com.ironhack.finbankspetros.model.SubAccount;
import com.ironhack.finbankspetros.model.Transaction;
import com.ironhack.finbankspetros.service.SubAccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/sub_account")
public class SubAccountController {

    private final SubAccountService subAccountService;

    public SubAccountController(SubAccountService subAccountService) {
        this.subAccountService = subAccountService;
    }

    //------------------------------------------------------------------------------------------------------------------

    //GET       -       Get All SubAccounts
    @GetMapping()
    public List<SubAccount> getAllSubAccounts() {
        return subAccountService.getAllSubAccounts();
    }

    //GET       -       Get SubAccount by ID
    @GetMapping("/id/{id}")
    public Optional<SubAccount> getSubAccountById(@PathVariable long id) {
        return subAccountService.getSubAccountById(id);
    }

    //GET       -       Get SubAccount by IBAN
    @GetMapping("/iban/{iban}")
    public Optional<SubAccount> getSubAccountByIban(@PathVariable String iban) {
        return subAccountService.getSubAccountByIban(iban);
    }

    //PUT       -       Update SubAccount
    @PutMapping("/id/{id}")
    public SubAccount updateSubAccount(@PathVariable long id, @RequestBody SubAccount subAccount) {
        return subAccountService.updateSubAccount(id,subAccount);
    }

    //DELETE    -       Delete SubAccount
    @DeleteMapping("/id/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSubAccount(@PathVariable long id){
        subAccountService.deleteSubAccount(id);
    }

    //PUT       -       Add Transaction to SubAccount
    @PutMapping("/id/{id}/transactions")
    public SubAccount addTransactionToSubAccount (@PathVariable long id, @RequestBody Transaction transaction){
        SubAccount updatedSubAccount  = subAccountService.addTransactionToSubAccount(id,transaction);
        return ResponseEntity.ok(updatedSubAccount).getBody();
    }
}
