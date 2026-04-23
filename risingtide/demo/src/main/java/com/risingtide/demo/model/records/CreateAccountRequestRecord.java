package com.risingtide.demo.model.records;

import java.util.Objects;

import com.risingtide.demo.model.enums.AccountTypeEnum;


public record CreateAccountRequestRecord(String customerName, String customerMobile, String customerEmail, String address1, String address2, AccountTypeEnum accountType) {
    public void validateRequest(){
        Objects.requireNonNull(this.customerName, "Customer Name is required field.");
        Objects.requireNonNull(this.customerMobile, "Customer Mobile is required field.");
        Objects.requireNonNull(this.customerEmail, "Customer Email is required field.");
        Objects.requireNonNull(this.address1, "Customer Address is required field.");
        Objects.requireNonNull(this.accountType, "Account Type is required field.");
    }
}
