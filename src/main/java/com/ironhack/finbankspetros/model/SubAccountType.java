package com.ironhack.finbankspetros.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name="sub_account_type")
public class SubAccountType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="sub_account_type_id")
    private Long id;

    @Column(name="sub_account_type", unique = true, nullable = false)
    private String name;

    @Column(name="sub_account_type_color")
    private String color;

    @OneToMany(mappedBy = "subAccountType", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SubAccount> subAccounts = new ArrayList<>();

    public SubAccountType(){
    }

    public SubAccountType(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getSubAccountType() {
        return name;
    }

    public void setSubAccountType(String name) {
        this.name = name;
    }
}
