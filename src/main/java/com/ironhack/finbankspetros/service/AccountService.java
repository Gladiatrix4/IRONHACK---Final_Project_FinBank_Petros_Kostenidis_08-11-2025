package com.ironhack.finbankspetros.service;

import com.ironhack.finbankspetros.model.Account;
import com.ironhack.finbankspetros.model.SubAccount;
import com.ironhack.finbankspetros.repository.AccountRepository;
import com.ironhack.finbankspetros.repository.SubAccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final SubAccountRepository subAccountRepository;

    public AccountService(AccountRepository accountRepository, SubAccountRepository subAccountRepository) {
        this.accountRepository = accountRepository;
        this.subAccountRepository = subAccountRepository;
    }

    //------------------------------------------------------------------------------------------------------------------

    //Get All Accounts
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    //Get Account by ID
    public Optional<Account> getAccountById(long id) {
        return accountRepository.findById(id);
    }

    //Get Account by Name
    public List<Account> getAccountByName(String name) {
        return accountRepository.findByName(name);
    }

    //Update Account
    public Account updateAccount(Long id,Account updatedAccount) {
        Account existingAccount = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id " + id));

        if (updatedAccount.getName() != null)
            existingAccount.setName(updatedAccount.getName());

        if (updatedAccount.getAbbreviation() != null)
            existingAccount.setAbbreviation(updatedAccount.getAbbreviation());

        if (updatedAccount.getColor() != null)
            existingAccount.setColor(updatedAccount.getColor());

        return accountRepository.save(existingAccount);
    }

    //Delete Account
    public void deleteAccount(Long id){
        if (!accountRepository.existsById(id)) {
            throw new RuntimeException("Account not found with id " + id);
        }
        accountRepository.deleteById(id);
    }

    //Add SubAccount to Account
    @Transactional
    public Account addSubAccountToAccount(Long id, SubAccount subAccount) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id " + id));

        subAccount.setAccount(account);
        subAccountRepository.save(subAccount);

        account.getSubAccounts().add(subAccount);
        return accountRepository.save(account);
    }
























}
