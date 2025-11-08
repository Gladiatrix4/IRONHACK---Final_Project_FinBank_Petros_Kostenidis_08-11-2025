package com.ironhack.finbankspetros.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.List;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name="account")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="account_id")
    private Long id;

    @Column(name="account_name")
    private String name;

    @Column(name="account_abbreviation")
    private String abbreviation;

    @Column(name="account_color")
    private String color;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "my_user_id")
    @JsonIgnoreProperties("accounts")
    private MyUser myUser;

    @OneToMany(mappedBy = "account",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JsonIgnoreProperties("account")
    private List<SubAccount> subAccounts;

    public Account(){
    }

    public Account(String name, String abbreviation, String color) {
        this.name = name;
        this.abbreviation = abbreviation;
        this.color = color;

    }public Account(String name, String abbreviation, String color, List<SubAccount> subAccounts) {
        this.name = name;
        this.abbreviation = abbreviation;
        this.color = color;
        this.subAccounts = subAccounts;
    }
    public Account(String name, String abbreviation, String color, MyUser myUser, List<SubAccount> subAccounts) {
        this.name = name;
        this.abbreviation = abbreviation;
        this.color = color;
        this.myUser = myUser;
        this.subAccounts = subAccounts;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public MyUser getMyUser() {
        return myUser;
    }

    public void setMyUser(MyUser myUser) {
        this.myUser = myUser;
    }

    public List<SubAccount> getSubAccounts() {
        return subAccounts;
    }

    public void setSubAccounts(List<SubAccount> subAccounts) {
        this.subAccounts = subAccounts;
    }
}
