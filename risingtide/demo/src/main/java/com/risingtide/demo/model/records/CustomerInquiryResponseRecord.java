package com.risingtide.demo.model.records;

import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.risingtide.demo.model.table.Account;

@JsonInclude(Include.NON_NULL)
public record CustomerInquiryResponseRecord(String customerNumber, String customerName, String customerMobile, String customerEmail, String address1, String address2, List<CustomerInquirySavingsRecord> savings, Integer transactionStatusCode, String transactionStatusDescriptioString) {
    public CustomerInquiryResponseRecord(Account account, Integer transactionStatusCode, String transactionStatusDescription){
        this(account.getId().toString(), 
        account.getCustomerName(), 
        account.getCustomerMobile(), 
        account.getCustomerEmail(), 
        account.getAddressOne(), 
        account.getAddressTwo(), 
        account.getSavings().stream().map(CustomerInquirySavingsRecord::new).collect(Collectors.toList()), 
        transactionStatusCode, 
        transactionStatusDescription);
    }

    public CustomerInquiryResponseRecord(Integer transactionStatusCode, String transactionStatusDescription){
        this(null, 
        null, 
        null, 
        null, 
        null, 
        null, 
        null, 
        transactionStatusCode, 
        transactionStatusDescription);
    }
}