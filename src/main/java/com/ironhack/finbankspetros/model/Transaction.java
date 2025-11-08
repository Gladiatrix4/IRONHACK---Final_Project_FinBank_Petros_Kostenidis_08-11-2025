package com.ironhack.finbankspetros.model;

import com.ironhack.finbankspetros.enums.Attribute;
import com.ironhack.finbankspetros.enums.Currency;
import com.ironhack.finbankspetros.enums.Liability;
import com.ironhack.finbankspetros.enums.TransactionType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="transaction_id")
    private Long id;

    //------------------------------------------------------------------------------------------------------------------

    @Column(name = "value_time")
    private LocalTime valueTime;

    @Column(name = "value_date", nullable = false)
    private LocalDate valueDate;

    @Column(name = "booking_date", nullable = false)
    private LocalDate bookingDate;

    // SubAccount link (core relation)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sub_account_id", nullable = false)
    private SubAccount subAccount;

    //subAccount    --->    iban

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type", nullable = false)
    private TransactionType transactionType;

    //subAccount    --->    currency

    @Column(name = "booking_text", nullable = false, length = 250)
    private String bookingText;

    @Column(name = "default_category", nullable = false)
    private String defaultCategory;

    @Column(name = "default_amount", precision = 19, scale = 4, nullable = false)
    private BigDecimal defaultAmount;

    @Column(name = "amount", precision = 19, scale = 4)
    private BigDecimal amount;

    @Column(name = "cv_amount", precision = 19, scale = 4)
    private BigDecimal cvAmount;

    //subAccount    --->    MyUser
    //subAccount    --->    Account
    //subAccount    --->    SubAccountType

    @Enumerated(EnumType.STRING)
    @Column(name = "attribute")
    private Attribute attribute;

    @Enumerated(EnumType.STRING)
    @Column(name = "liability")
    private Liability liability;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id", nullable = true)
    private Category category;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sub_category_id")
    private SubCategory subCategory;

    @Column(name = "description", length = 250)
    private String description;

    @Column(name = "weight")
    private Integer weight;

    @Column(name = "month")
    private Integer month;

    @Column(name = "year")
    private Integer year;

    @PrePersist
    @PreUpdate
    public void autoFillDerivedFields() {
        if (valueDate != null) {
            this.month = valueDate.getMonthValue();
            this.year = valueDate.getYear();
        }
    }

    public Transaction() {
    }

    public Transaction(LocalTime valueTime, LocalDate valueDate, LocalDate bookingDate, SubAccount subAccount, TransactionType transactionType, String bookingText, String defaultCategory, BigDecimal defaultAmount) {
        this.valueTime = valueTime;
        this.valueDate = valueDate;
        this.bookingDate = bookingDate;
        this.subAccount = subAccount;
        this.transactionType = transactionType;
        this.bookingText = bookingText;
        this.defaultCategory = defaultCategory;
        this.defaultAmount = defaultAmount;
    }

    public Transaction(BigDecimal amount, BigDecimal cvAmount, Attribute attribute, Liability liability, Category category, SubCategory subCategory, String description, Integer weight) {
        this.amount = amount;
        this.cvAmount = cvAmount;
        this.attribute = attribute;
        this.liability = liability;
        this.category = category;
        this.subCategory = subCategory;
        this.description = description;
        this.weight = weight;
    }

    public LocalTime getValueTime() {
        return valueTime;
    }

    public void setValueTime(LocalTime valueTime) {
        this.valueTime = valueTime;
    }

    public LocalDate getValueDate() {
        return valueDate;
    }

    public void setValueDate(LocalDate valueDate) {
        this.valueDate = valueDate;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public SubAccount getSubAccount() {
        return subAccount;
    }

    public void setSubAccount(SubAccount subAccount) {
        this.subAccount = subAccount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public String getBookingText() {
        return bookingText;
    }

    public void setBookingText(String bookingText) {
        this.bookingText = bookingText;
    }

    public String getDefaultCategory() {
        return defaultCategory;
    }

    public void setDefaultCategory(String defaultCategory) {
        this.defaultCategory = defaultCategory;
    }

    public BigDecimal getDefaultAmount() {
        return defaultAmount;
    }

    public void setDefaultAmount(BigDecimal defaultAmount) {
        this.defaultAmount = defaultAmount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getCvAmount() {
        return cvAmount;
    }

    public void setCvAmount(BigDecimal cvAmount) {
        this.cvAmount = cvAmount;
    }

    public Attribute getAttribute() {
        return attribute;
    }

    public void setAttribute(Attribute attribute) {
        this.attribute = attribute;
    }

    public Liability getLiability() {
        return liability;
    }

    public void setLiability(Liability liability) {
        this.liability = liability;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public SubCategory getSubCategory() {
        return subCategory;
    }

    public void setSubCategory(SubCategory subCategory) {
        this.subCategory = subCategory;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getWeight() {
        return weight;
    }

    public void setWeight(Integer weight) {
        this.weight = weight;
    }

    public Integer getMonth() {
        return month;
    }

    public void setMonth(Integer month) {
        this.month = month;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }
}
