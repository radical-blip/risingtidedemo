package com.risingtide.demo.model.table;

import com.risingtide.demo.model.enums.AccountTypeEnum;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Entity
public class Savings extends BaseEntity{
    
    @Enumerated(EnumType.STRING)
    AccountTypeEnum accountType;
    Double balance;

    public Savings() {
        super();
    }

    public Savings(AccountTypeEnum accountType, Double balance) {
        this.accountType = accountType;
        this.balance = balance;
    }

    public AccountTypeEnum getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountTypeEnum accountType) {
        this.accountType = accountType;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
    
}
