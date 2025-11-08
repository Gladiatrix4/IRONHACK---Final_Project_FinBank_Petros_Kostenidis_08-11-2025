package com.ironhack.finbankspetros.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ironhack.finbankspetros.enums.Currency;
import jakarta.persistence.*;

import java.util.List;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name="sub_account")
public class SubAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="sub_account_id")
    private Long id;

    @Column(name="sub_account_iban", unique = true, nullable = false)
    private String iban;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sub_accountType_id")
    private SubAccountType subAccountType;

    @Enumerated(EnumType.STRING)
    @Column(name = "sub_account_currency")
    private Currency currency;

    @Column(name="sub_account_exchangerate")
    private double exchangeRate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id")
    @JsonIgnoreProperties({"subAccounts", "myUser"})
    private Account account;

    @OneToMany(mappedBy = "subAccount",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JsonIgnoreProperties("subAccount")
    private List<Transaction> transactions;

    public SubAccount() {
    }

    public SubAccount(String iban, Currency currency, double exchangeRate) {
        this.iban = iban;
        this.currency = currency;
        this.exchangeRate = exchangeRate;
    }

    public SubAccount(String iban, SubAccountType subAccountType, Currency currency, double exchangeRate) {
        this.iban = iban;
        this.subAccountType = subAccountType;
        this.currency = currency;
        this.exchangeRate = exchangeRate;
    }

    public SubAccount(String iban, SubAccountType subAccountType, Currency currency, double exchangeRate, Account account) {
        this.iban = iban;
        this.subAccountType = subAccountType;
        this.currency = currency;
        this.exchangeRate = exchangeRate;
        this.account = account;
    }

    public SubAccount(String iban, SubAccountType subAccountType, Currency currency, double exchangeRate, Account account, List<Transaction> transactions) {
        this.iban = iban;
        this.subAccountType = subAccountType;
        this.currency = currency;
        this.exchangeRate = exchangeRate;
        this.account = account;
        this.transactions = transactions;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public SubAccountType getSubAccountType() {
        return subAccountType;
    }

    public void setSubAccountType(SubAccountType subAccountType) {
        this.subAccountType = subAccountType;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public double getExchangeRate() {
        return exchangeRate;
    }

    public void setExchangeRate(double exchangeRate) {
        this.exchangeRate = exchangeRate;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
