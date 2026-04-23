package com.risingtide.demo.model.records;

import com.risingtide.demo.model.table.Savings;

public record CustomerInquirySavingsRecord(Integer accountNumber, String accountType, Double availableBalance) {
    public CustomerInquirySavingsRecord(Savings savings){
        this(savings.getId(), savings.getAccountType().getTypeName(), savings.getBalance());
    }
}