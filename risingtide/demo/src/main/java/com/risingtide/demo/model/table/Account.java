package com.risingtide.demo.model.table;

import java.util.HashSet;
import java.util.Set;

import com.risingtide.demo.model.records.CreateAccountRequestRecord;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;

@Entity
public class Account extends BaseEntity {

    String customerName;
    String customerMobile;
    String customerEmail;
    String addressOne;
    String addressTwo;
    @JoinColumn
    @OneToMany(fetch = FetchType.LAZY)
    Set<Savings> savings;


    public Account(){
        super();
    }

    public Account(CreateAccountRequestRecord request){
        this.customerName = request.customerName();
        this.customerMobile = request.customerMobile();
        this.customerEmail = request.customerEmail();
        this.addressOne = request.address1();
        this.addressTwo = request.address2();
        this.savings = new HashSet<Savings>();
    }

    public Account(String customerName, String customerMobile, String customerEmail, String addressOne,
            String addressTwo, Set<Savings> savings) {
        this.customerName = customerName;
        this.customerMobile = customerMobile;
        this.customerEmail = customerEmail;
        this.addressOne = addressOne;
        this.addressTwo = addressTwo;
        this.savings = savings;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerMobile() {
        return customerMobile;
    }

    public void setCustomerMobile(String customerMobile) {
        this.customerMobile = customerMobile;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getAddressOne() {
        return addressOne;
    }

    public void setAddressOne(String addressOne) {
        this.addressOne = addressOne;
    }

    public String getAddressTwo() {
        return addressTwo;
    }

    public void setAddressTwo(String addressTwo) {
        this.addressTwo = addressTwo;
    }

    public Set<Savings> getSavings() {
        return savings;
    }

    public void setSavings(Set<Savings> savings) {
        this.savings = savings;
    }

    
}
