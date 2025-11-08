package com.ironhack.finbankspetros.service;

import com.ironhack.finbankspetros.model.*;
import com.ironhack.finbankspetros.repository.CategoryRepository;
import com.ironhack.finbankspetros.repository.SubCategoryRepository;
import com.ironhack.finbankspetros.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {


    private final TransactionRepository transactionRepository;
    private final CategoryRepository categoryRepository;
    private final SubCategoryRepository  subCategoryRepository;

    public TransactionService(TransactionRepository transactionRepository, CategoryRepository categoryRepository, SubCategoryRepository subCategoryRepository) {
        this.transactionRepository = transactionRepository;
        this.categoryRepository = categoryRepository;
        this.subCategoryRepository = subCategoryRepository;
    }

    //------------------------------------------------------------------------------------------------------------------

    //Get All Transaction
    public List<Transaction> getAllTransactions(){
        return transactionRepository.findAll();
    }

    //Get Transaction by ID
    public Optional<Transaction> getTransactionById(long id) {
        return transactionRepository.findById(id);
    }

    //Get Transaction by MyUser
    public List<Transaction> getTransactionsByMyUser(long userId) {
        return transactionRepository.getTransactionsByMyUser(userId);
    }

    //Get Transaction by Account
    public List<Transaction> getTransactionsByAccount(long accountId) {
        return transactionRepository.getTransactionsByAccount(accountId);
    }

    //Get Transaction by SubAccount
    public List<Transaction> getTransactionsBySubAccount(long subAccountId) {
        return transactionRepository.getTransactionsBySubAccount(subAccountId);
    }

    //Categorise Transaction
    @Transactional
    public Transaction categoriseTransaction(Long id,Transaction  categorisedTransaction){
        Transaction existingTransaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id " + id));

        if (categorisedTransaction.getAmount() != null)
            existingTransaction.setAmount(categorisedTransaction.getAmount());

        if (categorisedTransaction.getCvAmount() != null)
            existingTransaction.setCvAmount(categorisedTransaction.getCvAmount());

        if (categorisedTransaction.getAttribute() != null)
            existingTransaction.setAttribute(categorisedTransaction.getAttribute());

        if (categorisedTransaction.getLiability() != null)
            existingTransaction.setLiability(categorisedTransaction.getLiability());

        Category category = null;
        SubCategory subCategory = null;

        if (categorisedTransaction.getCategory() != null) {
            category = categoryRepository.findById(categorisedTransaction.getCategory().getId())
                    .orElseThrow(() -> new RuntimeException("Category not found with id " + id));
        }

        if (categorisedTransaction.getSubCategory() != null) {
            subCategory = subCategoryRepository.findById(categorisedTransaction.getSubCategory().getId())
                    .orElseThrow(() -> new RuntimeException("SubCategory not found with id " + id));
        }

        // Validation: subcategory belongs to category
        if (category != null && subCategory != null) {
            if (!subCategory.getCategory().getId().equals(category.getId())) {
                throw new RuntimeException("SubCategory does not belong to the selected Category");
            }
        }

        existingTransaction.setCategory(category);
        existingTransaction.setSubCategory(subCategory);

        if (categorisedTransaction.getDescription() != null)
            existingTransaction.setDescription(categorisedTransaction.getDescription());

        if (categorisedTransaction.getWeight() != null)
            existingTransaction.setWeight(categorisedTransaction.getWeight());

        return transactionRepository.save(existingTransaction);
    }

    //Delete Transaction
    public void deleteTransaction(Long id){
        if (!transactionRepository.existsById(id)) {
            throw new RuntimeException("SubAccount not found with id " + id);
        }
        transactionRepository.deleteById(id);
    }

}
