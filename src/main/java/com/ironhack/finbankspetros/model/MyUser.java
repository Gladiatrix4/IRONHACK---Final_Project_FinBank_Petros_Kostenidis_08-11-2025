package com.ironhack.finbankspetros.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.List;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@DiscriminatorColumn(name = "user_type")
@Entity
@Table(name = "my_user")
@Inheritance(strategy = InheritanceType.JOINED)
public class MyUser{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="my_user_id")
    private Long id;

    @Column(name="my_user_name", unique = true, nullable = false)
    private String name;

    @Column(name="my_user_abbreviation")
    private String abbreviation;

    @Column(name="my_user_color")
    private String color;

    @OneToMany(mappedBy = "myUser", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JsonIgnoreProperties("myUser")
    private List<Account> accounts;

    public MyUser(){
    }

    public MyUser(String name, String abbreviation, String color, List<Account> accounts) {
        this.name = name;
        this.abbreviation = abbreviation;
        this.color = color;
        this.accounts = accounts;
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

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }
}
