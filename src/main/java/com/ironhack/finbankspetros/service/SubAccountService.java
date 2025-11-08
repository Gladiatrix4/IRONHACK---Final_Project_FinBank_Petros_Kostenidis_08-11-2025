package com.ironhack.finbankspetros.service;

import com.ironhack.finbankspetros.model.SubAccount;
import com.ironhack.finbankspetros.model.Transaction;
import com.ironhack.finbankspetros.repository.SubAccountRepository;
import com.ironhack.finbankspetros.repository.SubAccountTypeRepository;
import com.ironhack.finbankspetros.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubAccountService {

    private final SubAccountRepository subAccountRepository;
    private final TransactionRepository transactionRepository;

    public SubAccountService(SubAccountRepository subAccountRepository, TransactionRepository transactionRepository) {
        this.subAccountRepository = subAccountRepository;
        this.transactionRepository = transactionRepository;
    }

    //------------------------------------------------------------------------------------------------------------------

    //Get All SubAccounts
    public List<SubAccount> getAllSubAccounts() {
        return subAccountRepository.findAll();
    }

    //Get SubAccount by ID
    public Optional<SubAccount> getSubAccountById(long id) {
        return subAccountRepository.findById(id);
    }

    //Get SubAccount by IBAN
    public Optional<SubAccount> getSubAccountByIban(String iban) {
        return subAccountRepository.findByIban(iban);
    }

    //Update SubAccount
    public SubAccount updateSubAccount(Long id,SubAccount updatedSubAccount) {
        SubAccount existingSubAccount = subAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SubAccount not found with id " + id));

        if (updatedSubAccount.getIban() != null)
            existingSubAccount.setIban(updatedSubAccount.getIban());

        if (updatedSubAccount.getSubAccountType() != null)
            existingSubAccount.setSubAccountType(updatedSubAccount.getSubAccountType());

        if (updatedSubAccount.getCurrency() != null)
            existingSubAccount.setCurrency(updatedSubAccount.getCurrency());

        if (updatedSubAccount.getExchangeRate() != 0)
            existingSubAccount.setExchangeRate(updatedSubAccount.getExchangeRate());

        return subAccountRepository.save(existingSubAccount);
    }

    //Delete SubAccount
    public void deleteSubAccount(Long id){
        if (!subAccountRepository.existsById(id)) {
            throw new RuntimeException("SubAccount not found with id " + id);
        }
        subAccountRepository.deleteById(id);
    }

    //Add Transaction to SubAccount
    public SubAccount addTransactionToSubAccount(Long id, Transaction transaction) {
        SubAccount subAccount = subAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SubAccount not found with id " + id));

        transaction.setSubAccount(subAccount);
        transactionRepository.save(transaction);

        subAccount.getTransactions().add(transaction);
        return subAccountRepository.save(subAccount);
    }


}
