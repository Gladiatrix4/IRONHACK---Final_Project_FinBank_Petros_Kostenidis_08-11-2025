package com.ironhack.finbankspetros.controller;

import com.ironhack.finbankspetros.model.Transaction;
import com.ironhack.finbankspetros.service.TransactionService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    //------------------------------------------------------------------------------------------------------------------

    //GET       -       Get All Transaction
    @GetMapping()
    public List<Transaction> getAllTransactions(){
        return  transactionService.getAllTransactions();
    }

    //GET       -       Get Transaction by ID
    @GetMapping("/id/{id}")
    public Optional<Transaction> getTransactionById(@PathVariable long id){
        return transactionService.getTransactionById(id);
    }

    //GET       -       Get Transaction by MyUser
    @GetMapping("/my_user/{id}")
    public List<Transaction> getTransactionsByMyUser(@PathVariable long id){
        return transactionService.getTransactionsByMyUser(id);
    }

    //GET       -       Get Transaction by Account
    @GetMapping("/account/{id}")
    public List<Transaction> getTransactionsByAccount(@PathVariable long id){
        return transactionService.getTransactionsByAccount(id);
    }

    //GET       -       Get Transaction by SubAccount
    @GetMapping("/sub_account/{id}")
    public List<Transaction> getTransactionsBySubAccount(@PathVariable long id){
        return transactionService.getTransactionsBySubAccount(id);
    }

    //PUT       -       Categorise Transaction
    @PutMapping("/id/{id}")
    public Transaction categoriseTransaction(@PathVariable long id, @RequestBody Transaction transaction){
        return transactionService.categoriseTransaction(id, transaction);
    }

    //DELETE    -       Delete Transaction
    @DeleteMapping("/id/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTransaction(@PathVariable long id){
        transactionService.deleteTransaction(id);
    }







}
