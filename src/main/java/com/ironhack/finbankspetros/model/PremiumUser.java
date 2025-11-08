package com.ironhack.finbankspetros.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@PrimaryKeyJoinColumn(name = "my_user_id")
public class PremiumUser extends MyUser{

    @Column(name="subscription_level")
    private String subscriptionLevel;

    @Column(name="premium_start_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate premiumStartDate;

    public PremiumUser(){
        super();
    }

    public PremiumUser(String subscriptionLevel, LocalDate premiumStartDate) {
        this.subscriptionLevel = subscriptionLevel;
        this.premiumStartDate = premiumStartDate;
    }

    public PremiumUser(String name, String abbreviation, String color, List<Account> accounts, String subscriptionLevel, LocalDate premiumStartDate) {
        super(name, abbreviation, color, accounts);
        this.subscriptionLevel = subscriptionLevel;
        this.premiumStartDate = premiumStartDate;
    }

    public PremiumUser(MyUser baseUser, String subscriptionLevel, LocalDate premiumStartDate) {
        super(baseUser.getName(), baseUser.getAbbreviation(), baseUser.getColor(), baseUser.getAccounts());
        this.subscriptionLevel = subscriptionLevel;
        this.premiumStartDate = premiumStartDate;
    }

    public String getSubscriptionLevel() {
        return subscriptionLevel;
    }

    public void setSubscriptionLevel(String subscriptionLevel) {
        this.subscriptionLevel = subscriptionLevel;
    }

    public LocalDate getPremiumStartDate() {
        return premiumStartDate;
    }

    public void setPremiumStartDate(LocalDate premiumStartDate) {
        this.premiumStartDate = premiumStartDate;
    }
}
